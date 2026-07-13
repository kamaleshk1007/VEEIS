async function loadStatistics() {

    const response =
        await fetch("/api/v1/dashboard/statistics");

    const data =
        await response.json();

    document.getElementById("vehiclesInside").innerText =
        data.vehiclesInside;

    document.getElementById("todayEntries").innerText =
        data.todayEntries;

    document.getElementById("todayExits").innerText =
        data.todayExits;

    document.getElementById("activeCameras").innerText =
        data.activeCameras;

}

async function loadLatest() {

    const response =
        await fetch("/api/v1/dashboard/latest");

    const data =
        await response.json();

    document.getElementById("latestVehicle").innerText =
        data.vehicleNumber;

    document.getElementById("latestCamera").innerText =
        data.cameraCode;

    document.getElementById("latestStatus").innerText =
        data.movementStatus;

    document.getElementById("latestTime").innerText =
        data.detectedAt;

}

function populateTable(data) {

    const table =
        document.getElementById("movementTable");

    table.innerHTML = "";

    if (data.length === 0) {

        table.innerHTML = `

        <tr>

            <td colspan="6">

                No vehicle found.

            </td>

        </tr>

        `;

        return;

    }

    data.forEach(movement => {

        table.innerHTML += `

        <tr>

            <td>${movement.vehicleNumber}</td>

            <td>${movement.entryCamera}</td>

            <td>${movement.entryTime}</td>

            <td>${movement.exitCamera ?? "-"}</td>

            <td>${movement.exitTime ?? "-"}</td>

            <td>${movement.movementStatus}</td>

        </tr>

        `;

    });

}

async function loadHistory() {

    const response =
        await fetch("/api/v1/dashboard/history");

    const data =
        await response.json();

    populateTable(data);

}

async function searchVehicle() {

    const vehicle =

        document.getElementById("searchVehicle")

        .value

        .trim()

        .toUpperCase();

    if (vehicle === "") {

        loadHistory();

        return;

    }

    const response =
        await fetch(

            "/api/v1/dashboard/search?vehicle=" + vehicle

        );

    const data =
        await response.json();

    populateTable(data);

}

async function refreshDashboard() {

    await loadStatistics();

    await loadLatest();

    const searchText =
        document.getElementById("searchVehicle").value.trim();

    if (searchText === "") {

        await loadHistory();

    }

}

refreshDashboard();

setInterval(refreshDashboard, 5000);