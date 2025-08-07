const API_URL = "http://localhost:8080/api/v1/job";

// Initial load
$(document).ready(() => {
    loadJobs(); // Load all jobs
});

// Load all jobs
function loadJobs() {
    $.ajax({
        url: `${API_URL}/alljobs`,
        method: "GET",
        success: function (res) {
            renderJobs(res.data);
        },
        error: function () {
            alert("Failed to load jobs.");
        }
    });
}

// Render jobs in table
function renderJobs(jobs) {
    const tableBody = $("#jobsTableBody");
    tableBody.empty();

    jobs.forEach(job => {
        tableBody.append(`
            <tr>
                <td>${job.id}</td>
                <td>${job.jobTitle}</td>
                <td>${job.company}</td>
                <td>${job.location}</td>
                <td>${job.type}</td>
                <td>${job.status || 'N/A'}</td>
                <td>
                    <button class="btn btn-sm btn-warning me-2" onclick="editJob(${job.id})">Edit</button>
                    <button class="btn btn-sm btn-danger me-2" onclick="deleteJob(${job.id})">Delete</button>
                    <button class="btn btn-sm btn-info" onclick="toggleStatus(${job.id})">Status</button>
                </td>
            </tr>
        `);
    });
}

// Save Job
$("#saveJobBtn").click(() => {
    const jobData = {
        jobTitle: $("#jobTitle").val(),
        company: $("#companyName").val(),
        location: $("#jobLocation").val(),
        type: $("#jobType").val(),
        jobDescription: $("#jobDescription").val()
    };

    $.ajax({
        url: `${API_URL}/create`,
        method: "POST",
        contentType: "application/json",
        data: JSON.stringify(jobData),
        success: () => {
            loadJobs();
        },
        error: (xhr) => {
            alert("Failed to save job: " + xhr.responseJSON?.message);
        }
    });
});

// Edit job (fill modal)
function editJob(id) {
    $.get(`${API_URL}/alljobs`, function (res) {
        const job = res.data.find(j => j.id === id);
        if (job) {
            $("#editJobId").val(job.id);
            $("#editJobTitle").val(job.jobTitle);
            $("#editCompanyName").val(job.company);
            $("#editJobLocation").val(job.location);
            $("#editJobType").val(job.type);
            $("#editJobDescription").val(job.jobDescription);

            $("#editJobModal").modal("show");
        }
    });
}

// Update job
$("#updateJobBtn").click(() => {
    const jobData = {
        id: $("#editJobId").val(),
        jobTitle: $("#editJobTitle").val(),
        company: $("#editCompanyName").val(),
        location: $("#editJobLocation").val(),
        type: $("#editJobType").val(),
        jobDescription: $("#editJobDescription").val()
    };

    $.ajax({
        url: `${API_URL}/edit`,
        method: "PUT",
        contentType: "application/json",
        data: JSON.stringify(jobData),
        success: () => {
            loadJobs();
        },
        error: () => {
            alert("Failed to update job.");
        }
    });
});

// Delete job
function deleteJob(id) {
    if (!confirm("Are you sure you want to delete this job?")) return;

    $.ajax({
        url: `${API_URL}/delete/${id}`,
        method: "DELETE",
        success: () => {
            loadJobs();
        },
        error: () => {
            alert("Failed to delete job.");
        }
    });
}

// Toggle Status
function toggleStatus(id) {
    $.ajax({
        url: `${API_URL}/status/${id}`,
        method: "PATCH",
        success: () => {
            loadJobs();
        },
        error: () => {
            alert("Failed to change status.");
        }
    });
}

// Search
$("#searchInput").on("input", function () {
    const keyword = $(this).val();
    if (keyword.length === 0) {
        loadJobs();
        return;
    }

    $.ajax({
        url: `${API_URL}/search/${keyword}`,
        method: "GET",
        success: function (res) {
            renderJobs(res.data);
        },
        error: () => {
            $("#jobsTableBody").empty().append(`<tr><td colspan="7">No jobs found.</td></tr>`);
        }
    });
});
