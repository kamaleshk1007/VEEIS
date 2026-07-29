function updateDateTime(){

    const now = new Date();

    document.getElementById("currentDate").innerHTML =
        now.toLocaleDateString("en-GB",{

            day:"2-digit",

            month:"short",

            year:"numeric"

        });

    document.getElementById("currentTime").innerHTML =
        now.toLocaleTimeString([],{

            hour:"2-digit",

            minute:"2-digit"

        });

}

updateDateTime();

setInterval(updateDateTime,1000);