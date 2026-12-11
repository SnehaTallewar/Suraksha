
document.addEventListener("DOMContentLoaded", function () {
    const banner = document.getElementById("suraksha-overdue-alert");
    const message = document.getElementById("suraksha-overdue-message");
    const destinations = document.getElementById(
        "suraksha-overdue-destinations"
    );
    const dismissButton = document.getElementById(
        "dismiss-suraksha-alert"
    );

    if (!banner || !message || !destinations || !dismissButton) {
        console.error(
            "Suraksha alert elements not found. Check the Thymeleaf fragment."
        );
        return;
    }

    let currentSignature = "";
    let dismissedSignature = "";

    dismissButton.addEventListener("click", function () {
        dismissedSignature = currentSignature;
        banner.style.display = "none";
    });

    async function checkOverdueJourneys() {
        try {
            const response = await fetch("/api/overdue-alerts", {
                method: "GET",
                cache: "no-store",
                headers: {
                    "Accept": "application/json"
                }
            });

            if (!response.ok) {
                throw new Error("HTTP " + response.status);
            }

            const journeys = await response.json();


			if (!Array.isArray(journeys) || journeys.length === 0) {
			    currentSignature = "";
			    dismissedSignature = "";
			    banner.style.display = "none";

			    updateSafetyStatus(false);
			    return;
			}

			updateSafetyStatus(true);
if (!Array.isArray(journeys) || journeys.length === 0) {
                currentSignature = "";
                dismissedSignature = "";
                banner.style.display = "none";
                return;
            }

            const signature = journeys
                .map(journey => String(journey.journeyId))
                .sort()
                .join(",");

            currentSignature = signature;

            message.textContent = journeys.length === 1
                ? "One journey is overdue. Please confirm that you are safe."
                : journeys.length +
                  " journeys are overdue. Please confirm that you are safe.";

            const destinationNames = journeys
                .map(journey => journey.destination)
                .filter(Boolean);

            destinations.textContent = destinationNames.length
                ? "Destination: " + destinationNames.join(", ")
                : "";

            if (dismissedSignature !== signature) {
                banner.style.display = "block";
            }

        } catch (error) {
            console.error("Suraksha overdue alert error:", error);
        }
    }

    checkOverdueJourneys();
    setInterval(checkOverdueJourneys, 10000);
});

function updateSafetyStatus(isOverdue) {
    const circle = document.getElementById("safety-status-circle");
    const label = document.getElementById("safety-status-label");
    const detail = document.getElementById("safety-status-detail");

    // Other pages may not contain the dashboard status circle.
    if (!circle || !label || !detail) {
        return;
    }

    if (isOverdue) {
        label.textContent = "UNSAFE";
        detail.textContent = "Journey is overdue";
        circle.classList.add("overdue-state");
    } else {
        label.textContent = "SAFE";
        detail.textContent = "Right now";
        circle.classList.remove("overdue-state");
    }
}

