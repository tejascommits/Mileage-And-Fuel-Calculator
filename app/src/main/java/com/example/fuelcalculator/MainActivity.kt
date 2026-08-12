package com.example.fuelcalculator

import android.content.Intent
import android.net.Uri
import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MileageCalculator()
        }
    }
}


@Composable
fun MileageCalculator() {

    var distance by remember { mutableStateOf("") }
    var fuel by remember { mutableStateOf("") }
    var fuelPrice by remember { mutableStateOf("") }

    var mileageResult by remember { mutableStateOf("") }
    var totalCostResult by remember { mutableStateOf("") }
    var costPerKmResult by remember { mutableStateOf("") }
    var fuelRequiredResult by remember { mutableStateOf("") }

    var isFuelRequiredMode by remember { mutableStateOf(false) }

    val context = LocalContext.current


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 85.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // TITLE

        Text(
            text = "Mileage and Fuel Calculator",
            color = Color.Black,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )


        // LINKEDIN NAME

        Text(
            text = "By Tejas Londhe",
            color = Color.Black,
            fontSize = 10.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.clickable {

                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(
                        "https://www.linkedin.com/in/tejas-londhe-4a2155339"
                    )
                )

                context.startActivity(intent)
            }
        )


        Spacer(modifier = Modifier.height(25.dp))


        // MODE BUTTONS

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            horizontalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = {

                    isFuelRequiredMode = false

                    mileageResult = ""
                    totalCostResult = ""
                    costPerKmResult = ""
                    fuelRequiredResult = ""
                },

                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),

                colors = ButtonDefaults.buttonColors(
                    containerColor =
                        if (!isFuelRequiredMode)
                            Color.Black
                        else
                            Color.LightGray,

                    contentColor =
                        if (!isFuelRequiredMode)
                            Color.White
                        else
                            Color.Black
                )
            ) {

                Text(
                    text = "Mileage & Cost",
                    fontSize = 14.sp
                )
            }


            Spacer(modifier = Modifier.width(8.dp))


            Button(
                onClick = {

                    isFuelRequiredMode = true

                    mileageResult = ""
                    totalCostResult = ""
                    costPerKmResult = ""
                    fuelRequiredResult = ""
                },

                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),

                colors = ButtonDefaults.buttonColors(
                    containerColor =
                        if (isFuelRequiredMode)
                            Color.Black
                        else
                            Color.LightGray,

                    contentColor =
                        if (isFuelRequiredMode)
                            Color.White
                        else
                            Color.Black
                )
            ) {

                Text(
                    text = "Fuel Required",
                    fontSize = 14.sp
                )
            }
        }


        Spacer(modifier = Modifier.height(25.dp))


        // DISTANCE

        OutlinedTextField(
            value = distance,

            onValueChange = {
                distance = it
            },

            label = {
                Text("Distance (km)")
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp),

            singleLine = true,

            colors = blackTextFieldColors()
        )


        Spacer(modifier = Modifier.height(12.dp))


        // SECOND FIELD

        OutlinedTextField(
            value = fuel,

            onValueChange = {
                fuel = it
            },

            label = {

                Text(
                    if (isFuelRequiredMode)
                        "Mileage (km/l)"
                    else
                        "Fuel consumed (litres)"
                )
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp),

            singleLine = true,

            colors = blackTextFieldColors()
        )


        Spacer(modifier = Modifier.height(12.dp))


        // FUEL PRICE

        OutlinedTextField(
            value = fuelPrice,

            onValueChange = {
                fuelPrice = it
            },

            label = {
                Text("Fuel price per litre (₹)")
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp),

            singleLine = true,

            colors = blackTextFieldColors()
        )


        Spacer(modifier = Modifier.height(20.dp))


        // CALCULATE BUTTON

        Button(
            onClick = {

                val distanceValue =
                    distance.toDoubleOrNull()

                val secondValue =
                    fuel.toDoubleOrNull()

                val priceValue =
                    fuelPrice.toDoubleOrNull()


                if (!isFuelRequiredMode) {

                    // MILEAGE & COST

                    if (
                        distanceValue != null &&
                        secondValue != null &&
                        priceValue != null &&
                        distanceValue > 0 &&
                        secondValue > 0 &&
                        priceValue >= 0
                    ) {

                        val mileage =
                            distanceValue / secondValue

                        val totalCost =
                            secondValue * priceValue

                        val costPerKm =
                            totalCost / distanceValue


                        mileageResult =
                            "Mileage: %.2f km/l"
                                .format(mileage)

                        totalCostResult =
                            "Total fuel cost: ₹%.2f"
                                .format(totalCost)

                        costPerKmResult =
                            "Cost per km: ₹%.2f"
                                .format(costPerKm)

                        fuelRequiredResult = ""

                    } else {

                        mileageResult =
                            "Please enter valid values."

                        totalCostResult = ""
                        costPerKmResult = ""
                        fuelRequiredResult = ""
                    }


                } else {

                    // FUEL REQUIRED

                    if (
                        distanceValue != null &&
                        secondValue != null &&
                        priceValue != null &&
                        distanceValue > 0 &&
                        secondValue > 0 &&
                        priceValue >= 0
                    ) {

                        val fuelNeeded =
                            distanceValue / secondValue

                        val totalCost =
                            fuelNeeded * priceValue


                        fuelRequiredResult =
                            "Fuel required: %.2f litres"
                                .format(fuelNeeded)

                        totalCostResult =
                            "Estimated fuel cost: ₹%.2f"
                                .format(totalCost)

                        mileageResult = ""
                        costPerKmResult = ""

                    } else {

                        fuelRequiredResult =
                            "Please enter valid values."

                        totalCostResult = ""
                        mileageResult = ""
                        costPerKmResult = ""
                    }
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            )
        ) {

            Text(
                text = "Calculate",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }


        Spacer(modifier = Modifier.height(20.dp))


        // RESULTS

        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            if (isFuelRequiredMode) {

                Text(
                    text = fuelRequiredResult,
                    color = Color.Black,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = totalCostResult,
                    color = Color.Black,
                    fontSize = 16.sp
                )

            } else {

                Text(
                    text = mileageResult,
                    color = Color.Black,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = totalCostResult,
                    color = Color.Black,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = costPerKmResult,
                    color = Color.Black,
                    fontSize = 16.sp
                )
            }
        }
    }
}


// BLACK TEXT FIELD COLORS

@Composable
fun blackTextFieldColors() =
    OutlinedTextFieldDefaults.colors(

        focusedTextColor = Color.Black,
        unfocusedTextColor = Color.Black,

        focusedLabelColor = Color.Black,
        unfocusedLabelColor = Color.Black,

        focusedBorderColor = Color.Black,
        unfocusedBorderColor = Color.Black,

        cursorColor = Color.Black
    )