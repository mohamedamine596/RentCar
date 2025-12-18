package com.example.rentcar.presentation.customer.booking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    viewModel: BookingViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToPayment: (String) -> Unit
) {
    val state by viewModel.state.collectAsState()

    // Navigate to payment on success
    LaunchedEffect(state.bookingSuccess) {
        if (state.bookingSuccess && state.booking != null) {
            onNavigateToPayment(state.booking!!.id)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Réservation") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            state.vehicle == null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Véhicule non trouvé")
                }
            }
            else -> {
                BookingForm(
                    state = state,
                    paddingValues = paddingValues,
                    onStartDateChange = { viewModel.updateStartDate(it) },
                    onEndDateChange = { viewModel.updateEndDate(it) },
                    onPickupLocationChange = { viewModel.updatePickupLocation(it) },
                    onDropoffLocationChange = { viewModel.updateDropoffLocation(it) },
                    onInsuranceChange = { viewModel.updateInsurance(it) },
                    onConfirmBooking = { viewModel.createBooking() },
                    onClearError = { viewModel.clearError() }
                )
            }
        }
    }
}

@Composable
fun BookingForm(
    state: BookingState,
    paddingValues: PaddingValues,
    onStartDateChange: (String) -> Unit,
    onEndDateChange: (String) -> Unit,
    onPickupLocationChange: (String) -> Unit,
    onDropoffLocationChange: (String) -> Unit,
    onInsuranceChange: (Boolean) -> Unit,
    onConfirmBooking: () -> Unit,
    onClearError: () -> Unit
) {
    val vehicle = state.vehicle!!
    val today = LocalDate.now()
    val formatter = DateTimeFormatter.ISO_LOCAL_DATE

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Vehicle Summary Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.DirectionsCar,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = vehicle.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${vehicle.brand} ${vehicle.model}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                    )
                }
                Text(
                    text = "${vehicle.pricePerDay}€/jour",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Dates Section
        Text(
            text = "Dates de location",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Start Date
        OutlinedTextField(
            value = state.startDate,
            onValueChange = onStartDateChange,
            label = { Text("Date de début") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.CalendarToday, contentDescription = null)
            },
            placeholder = { Text(today.format(formatter)) },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Quick date selection buttons for start date
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = { onStartDateChange(today.format(formatter)) },
                modifier = Modifier.weight(1f)
            ) {
                Text("Aujourd'hui", style = MaterialTheme.typography.bodySmall)
            }
            OutlinedButton(
                onClick = { onStartDateChange(today.plusDays(1).format(formatter)) },
                modifier = Modifier.weight(1f)
            ) {
                Text("Demain", style = MaterialTheme.typography.bodySmall)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // End Date
        OutlinedTextField(
            value = state.endDate,
            onValueChange = onEndDateChange,
            label = { Text("Date de fin") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.Event, contentDescription = null)
            },
            placeholder = { Text(today.plusDays(3).format(formatter)) },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Quick date selection buttons for end date
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = {
                    val start = if (state.startDate.isNotBlank()) {
                        try { LocalDate.parse(state.startDate, formatter) } catch (e: Exception) { today }
                    } else { today }
                    onEndDateChange(start.plusDays(3).format(formatter))
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("3 jours", style = MaterialTheme.typography.bodySmall)
            }
            OutlinedButton(
                onClick = {
                    val start = if (state.startDate.isNotBlank()) {
                        try { LocalDate.parse(state.startDate, formatter) } catch (e: Exception) { today }
                    } else { today }
                    onEndDateChange(start.plusDays(7).format(formatter))
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("1 semaine", style = MaterialTheme.typography.bodySmall)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Format: AAAA-MM-JJ (ex: ${today.format(formatter)})",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Locations Section
        Text(
            text = "Lieux de prise en charge et de retour",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = state.pickupLocation,
            onValueChange = onPickupLocationChange,
            label = { Text("Lieu de prise en charge") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.LocationOn, contentDescription = null)
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = state.dropoffLocation,
            onValueChange = onDropoffLocationChange,
            label = { Text("Lieu de retour") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(Icons.Default.Place, contentDescription = null)
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Insurance Option
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Shield,
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Assurance tous risques",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "15€ par jour",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                    )
                }
                Checkbox(
                    checked = state.hasInsurance,
                    onCheckedChange = onInsuranceChange
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Price Summary
        if (state.totalDays > 0) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Récapitulatif",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Divider()
                    Spacer(modifier = Modifier.height(12.dp))

                    PriceRow("Location (${state.totalDays} jour${if (state.totalDays > 1) "s" else ""})", "${state.subtotal}€")
                    if (state.hasInsurance) {
                        PriceRow("Assurance", "${state.insuranceCost}€")
                    }
                    PriceRow("TVA (8%)", "${state.tax}€")

                    Spacer(modifier = Modifier.height(12.dp))
                    Divider()
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Total",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${state.totalPrice}€",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Error Message
        if (state.error != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Error,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = state.error!!,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = onClearError) {
                        Icon(Icons.Default.Close, contentDescription = "Fermer")
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Confirm Button
        Button(
            onClick = onConfirmBooking,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = state.totalDays > 0 &&
                     state.startDate.isNotBlank() &&
                     state.endDate.isNotBlank() &&
                     state.pickupLocation.isNotBlank() &&
                     state.dropoffLocation.isNotBlank() &&
                     !state.isCreatingBooking,
            shape = RoundedCornerShape(12.dp)
        ) {
            if (state.isCreatingBooking) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Création en cours...")
            } else {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Confirmer la réservation",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun PriceRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}

