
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
                throw new Error(
                    "Overdue check failed: HTTP " + response.status
                );
            }

            const journeys = await response.json();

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

            message.textContent =
                journeys.length === 1
                    ? "One journey has passed its expected arrival time. Please confirm that you are safe."
                    : journeys.length +
                      " journeys have passed their expected arrival times. Please confirm that you are safe.";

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

    // Check again every 10 seconds while this page is open.
    setInterval(checkOverdueJourneys, 10000);
});
