// navbar.js
document.addEventListener("DOMContentLoaded", () => {
  const navbarContainer = document.getElementById("global-navbar");
 
  if (!navbarContainer) {
    console.warn("Global navbar target placeholder element (#global-navbar) was not found on this page layout.");
    return;
  }
 
  // Fetch session data from the 'user' key strictly for display strings
  const sessionData = localStorage.getItem("user");
  let doctorName = "Doctor";
  let initials = "DR";

  if (sessionData) {
    try {
      const user = JSON.parse(sessionData);
      if (user.name) {
        doctorName = user.name;
        const nameParts = doctorName.trim().split(/\s+/);
        if (nameParts.length > 1) {
          initials = (nameParts[0][0] + nameParts[nameParts.length - 1][0]).toUpperCase();
        } else {
          initials = doctorName.substring(0, 2).toUpperCase();
        }
      }
    } catch (e) {
      console.error("Error parsing user session data:", e);
    }
  }

  // Inject CSS Styles and HTML Structure directly into the page matrix
  navbarContainer.innerHTML = `
    <style>
      /* ===== Navbar Base Styles ===== */
      .navbar-brand { 
        font-weight: 700; 
        color: #1a56db !important; 
        font-size: 1.4rem; 
      }

      /* ===== Profile Dropdown Trigger Pill ===== */
      .profile-dropdown-toggle {
        cursor: pointer;
        padding: 6px 12px;
        border-radius: 50px;
        background-color: #f8fafc;
        border: 1px solid #e2e8f0;
        transition: all 0.2s ease-in-out;
      }

      .profile-dropdown-toggle:hover {
        background-color: #f1f5f9;
        border-color: #cbd5e1;
      }

      /* ===== The Dropdown Menu Wrapper ===== */
      .dropdown-menu {
        border: 1px solid #e2e8f0;
        box-shadow: 0 10px 25px -5px rgba(0,0,0,0.05), 0 8px 10px -6px rgba(0,0,0,0.05);
        border-radius: 12px;
        padding: 6px;
        margin-top: 8px !important;
      }

      /* ===== Individual Menu Options ===== */
      .dropdown-item {
        font-size: 0.85rem;
        padding: 10px 16px;
        font-weight: 500;
        border-radius: 8px;
        color: #334155;
        transition: background-color 0.15s ease;
      }

      .dropdown-item:hover {
        background-color: #f1f5f9;
      }

      /* ===== Logout Danger Button Hover ===== */
      .dropdown-item.text-danger:hover {
        background-color: #fee2e2 !important;
        color: #dc2626 !important;
      }
    </style>

    <nav class="navbar navbar-expand-lg navbar-light bg-white shadow-sm mb-4">
      <div class="container">
        <a class="navbar-brand text-primary fw-bold fs-4 text-decoration-none" href="#">
          <i class="bi bi-hospital"></i> MediCare
        </a>
        <div class="d-flex align-items-center gap-3">
          <a href="http://localhost:8081/doctor_dashboard.html" class="text-decoration-none text-dark" style="font-size:0.85rem; font-weight:600;">
            <i class="bi bi-house-door me-1"></i> Dashboard
          </a>
          
          <div class="dropdown">
            <div class="d-flex align-items-center gap-2 profile-dropdown-toggle" id="profileDropdown" data-bs-toggle="dropdown" aria-expanded="false">
              <div class="text-white rounded-circle d-flex align-items-center justify-content-center shadow-sm"
                   style="width:34px; height:34px; font-size:0.8rem; font-weight:700; background: linear-gradient(135deg, #1A56DB, #3B82F6); letter-spacing: 0.5px; border: 2px solid #fff;"
                   id="avatarInitials">${initials}</div>
              <div class="d-none d-sm-block text-start">
                <div style="font-size:0.8rem; font-weight:700; color:#1f2937; line-height:1.2;" id="navName">${doctorName}</div>

              </div>
            </div>
            <ul class="dropdown-menu dropdown-menu-end shadow" aria-labelledby="profileDropdown">
              <li>
                <a class="dropdown-item" href="http://localhost:8081/doctor_dashboard.html">
                  <i class="bi bi-person-gear me-2 text-primary" style="font-size: 1rem;"></i> My Schedule
                </a>
              </li>
              <li><hr class="dropdown-divider"></li>
              <li>
                <a class="dropdown-item text-danger" href="#" id="logoutBtn">
                  <i class="bi bi-box-arrow-right me-2" style="font-size: 1rem;"></i> Logout
                </a>
              </li>
            </ul>
          </div>
        </div>
      </div>
    </nav>
  `;
 
  // Bind the core logging out actions dynamically
  const logoutButton = document.getElementById("logoutBtn");
  if (logoutButton) {
    logoutButton.addEventListener("click", (e) => {
      e.preventDefault();
      localStorage.removeItem("user");
      window.location.href = "/login.html";
    });
  }
});