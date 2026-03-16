(function () {
  document.addEventListener("click", function (e) {
    if (e.target.classList.contains("load-button")) {

      const comp = e.target.closest(".button-load-details");
      const servletUrl = comp.dataset.servletUrl;
      const resultDiv = comp.querySelector(".result");

      fetch(servletUrl)
        .then(response => response.json())
        .then(data => {
          if (data.show === true) {
            resultDiv.style.display = "block";
            resultDiv.innerHTML = `
              <p>First Name: ${data.fname}</p>
              <p>Last Name: ${data.lname}</p>
              <p>Mother Name: ${data.mname}</p>
            `;
          }
        })
        .catch(err => console.error(err));
    }
  });
})();
