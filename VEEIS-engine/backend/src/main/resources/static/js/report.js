let currentPage = 0;
const pageSize = 100;

let currentMode = "month";

async function loadCurrentMonthReport(page = 0) {

    currentMode = "month";
    currentPage = page;

    const response = await fetch(
        `/api/v1/report/current-month?page=${page}&size=${pageSize}`
    );

    const result = await response.json();

    populateReportTable(result.content);

    document.getElementById("pageInfo").innerText =
        `Page ${result.number + 1} of ${result.totalPages}`;
}

async function loadCustomReport(page = 0) {

    currentMode = "custom";
    currentPage = page;

    const from =
        document.getElementById("fromDate").value;

    const to =
        document.getElementById("toDate").value;

    if (!from || !to) {

        alert("Select both dates.");

        return;
    }

    const response = await fetch(
        `/api/v1/report/custom?from=${from}&to=${to}&page=${page}&size=${pageSize}`
    );

    const result = await response.json();

    populateReportTable(result.content);

    document.getElementById("pageInfo").innerText =
        `Page ${result.number + 1} of ${result.totalPages}`;
}

function populateReportTable(data) {

    const table =
        document.getElementById("reportTable");

    if (data.length === 0) {

        table.innerHTML =
        `
        <tr>
            <td colspan="5">
                No Records Found
            </td>
        </tr>
        `;

        return;
    }

    let html = "";

    data.forEach(row => {

        html += `
        <tr>

            <td>${row.serialNumber}</td>

            <td>${row.vehicleNumber}</td>

            <td>${row.entryTime}</td>

            <td>${row.exitTime}</td>

            <td>${row.movementStatus}</td>

        </tr>
        `;

    });

    table.innerHTML = html;
}

function nextPage() {

    if (currentMode === "month") {

        loadCurrentMonthReport(currentPage + 1);

    } else {

        loadCustomReport(currentPage + 1);

    }

}

function previousPage() {

    if (currentPage === 0)
        return;

    if (currentMode === "month") {

        loadCurrentMonthReport(currentPage - 1);

    } else {

        loadCustomReport(currentPage - 1);

    }

}