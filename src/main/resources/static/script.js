const params = new URLSearchParams(window.location.search);

const car = params.get("car");
const servicetype = params.get("servicetype");

const carName = document.getElementById("carName");

const timeGroup = document.getElementById("timeGroup");
const placeGroup = document.getElementById("placeGroup");

const form = document.getElementById("bookingForm");


document.getElementById("serviceType").value = servicetype;
document.getElementById("serviceTypeName").value = car;

carName.textContent = car || "";

const from = document.getElementById("from");
const to = document.getElementById("to");
const place = document.getElementById("place");

function showField(element, show) {
    element.hidden = !show;

    element.querySelectorAll("input").forEach(input => {
        input.required = show;
    });
}

if (servicetype === "carshow") {

    carName.textContent = car
        ? "Booking: " + car
        : "Car Show Booking";

    showField(timeGroup, true);
    showField(placeGroup, true);
      form.action = "http://localhost:8080/users/carshow";
    form.method = "POST";

} 
else if (servicetype === "washing") {
  

    showField(timeGroup, false);
    showField(placeGroup, false);
     form.action = "http://localhost:8080/users/washing";
    form.method = "POST";
  carName.textContent = car
        ? "Booking: " + car
        : "Car Show Booking";
} 
else if (servicetype === "painting") {

   	carName.textContent = car
	      ? "Booking: " + car
	      : "Car Show Booking";

    showField(timeGroup, false);
    showField(placeGroup, false);
	form.action = "http://localhost:8080/users/painting";
	   form.method = "POST";

} 
else if (servicetype === "modify") {

    carName.textContent = car
        ? "Booking: " + car
        : "Car Show Booking";

    showField(timeGroup, false);
    showField(placeGroup, false);
    form.action = "http://localhost:8080/users/modify";
    form.method = "POST";

} 
else {

    carName.textContent = "Booking Form";

    showField(timeGroup, false);
    showField(placeGroup, false);
}


//login form









// admin operations


function getBookings(servicetype, btn) {

    if (btn) {
        document.querySelectorAll(".booking-nav button")
            .forEach(button => button.classList.remove("active"));

        btn.classList.add("active");
    }

    let url;

    if (servicetype === "all") {
        url = "http://localhost:8080/admin/bookings";
    } else {
        url = "http://localhost:8080/admin/bookings/servicetype?servicetype="
            + encodeURIComponent(servicetype);
    }

    fetch(url)
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to fetch bookings");
            }
            return response.json();
        })
        .then(data => {

            const table = document.getElementById("bookingTable");
            const head = document.getElementById("tableHead");

            table.innerHTML = "";
            head.innerHTML = "";

            if (data.length === 0) {
                table.innerHTML =
                    "<tr><td colspan='100'>No bookings found</td></tr>";
                return;
            }

            // Show only columns having at least one non-null value
            const columns = Object.keys(data[0]).filter(key =>
                data.some(booking =>
                    booking[key] !== null &&
                    booking[key] !== undefined &&
                    booking[key] !== ""
                )
            );

            // Create table headings
            columns.forEach(key => {
                head.innerHTML += `<th>${key}</th>`;
            });

            // Create table rows
            data.forEach(booking => {

                let row = "<tr>";

                columns.forEach(key => {
                    row += `<td>${booking[key] ?? ""}</td>`;
                });

                row += "</tr>";

                table.innerHTML += row;
            });

        })
        .catch(error => console.error(error));
}

// Initially load all bookings
window.onload = function () {

    if (document.getElementById("bookingTable")) {
        getBookings('all', document.querySelector('.booking-nav button'));
    }

};



console.log("Service Type:", document.getElementById("serviceType").value);
console.log("Service Type Name:", document.getElementById("serviceTypeName").value);





