let electoralData = [];


// ==========================
// Excel File Load
// ==========================

fetch("data/electoral_data.xlsx")

.then(response => response.arrayBuffer())

.then(data => {

    let workbook = XLSX.read(data, {
        type: "array"
    });


    let sheetName = workbook.SheetNames[0];

    let worksheet = workbook.Sheets[sheetName];


    electoralData = XLSX.utils.sheet_to_json(worksheet);


    console.log("Excel Loaded:", electoralData);


})

.catch(error => {

    console.log("Excel Load Error:", error);

});




// ==========================
// Get Elements
// ==========================

const searchBox = document.getElementById("search");

const results = document.getElementById("results");




// ==========================
// Search Function
// ==========================

searchBox.addEventListener("keyup", function(){


    if(electoralData.length === 0){

        results.innerHTML =

        `
        <div class="card">
        Excel Data Loading...
        </div>
        `;

        return;

    }



    let value = searchBox.value.toLowerCase().trim();



    if(value === ""){

        results.innerHTML = "";

        return;

    }



    let filtered = electoralData.filter(item =>


        String(item["Name of E/Area In English"] || "")
        .toLowerCase()
        .includes(value)


        ||


        String(item["Name of E/Area In Urdu"] || "")
        .includes(value)


        ||


        String(item["Block Code"] || "")
        .includes(value)


        ||


        String(item["Patwar Circle"] || "")
        .toLowerCase()
        .includes(value)


    );




    if(filtered.length === 0){


        results.innerHTML =

        `

        <div class="card">

        No Record Found

        </div>

        `;


        return;

    }




    // ==========================
    // Display Result Table
    // ==========================


    results.innerHTML =


    `

    <div class="total-record">

    Total Records Found: ${filtered.length}

    </div>



    <div class="table-container">


    <table class="result-table">


    <thead>

    <tr>

    <th>S.No</th>

    <th>Electoral Area (English)</th>

    <th>Electoral Area (Urdu)</th>

    <th>Block Code</th>

    <th>Patwar Circle</th>

    </tr>


    </thead>



    <tbody>


    ${
        filtered.map(item =>


        `

        <tr>


        <td>

        ${item["S.No"] || ""}

        </td>


        <td>

        ${item["Name of E/Area In English"] || ""}

        </td>


        <td>

        ${item["Name of E/Area In Urdu"] || ""}

        </td>


        <td>

        ${item["Block Code"] || ""}

        </td>


        <td>

        ${item["Patwar Circle"] || ""}

        </td>


        </tr>


        `


        ).join("")

    }


    </tbody>


    </table>


    </div>


    `;



});
// ==========================
// Clear Search Button
// ==========================

const clearBtn = document.getElementById("clear-btn");


clearBtn.addEventListener("click", function(){


    searchBox.value = "";

    results.innerHTML = "";


    searchBox.focus();


});