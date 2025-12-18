package com.example.rentcar.presentation.admin.vehicles

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.rentcar.domain.model.Vehicle
import com.example.rentcar.domain.model.VehicleStatus
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditVehicleScreen(
    vehicleId: String? = null,
    viewModel: VehicleManagementViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val isEditMode = vehicleId != null

    // Form state
    var name by remember { mutableStateOf("") }
    var brand by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Sedan") }
    var pricePerDay by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var seats by remember { mutableStateOf("") }
    var transmission by remember { mutableStateOf("Automatic") }
    var fuelType by remember { mutableStateOf("Gasoline") }
    var mileage by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var licensePlate by remember { mutableStateOf("") }
    var status by remember { mutableStateOf(VehicleStatus.AVAILABLE) }
    var showCategoryMenu by remember { mutableStateOf(false) }
    var showTransmissionMenu by remember { mutableStateOf(false) }
    var showFuelMenu by remember { mutableStateOf(false) }
    var showStatusMenu by remember { mutableStateOf(false) }

    // Load vehicle if in edit mode
    LaunchedEffect(vehicleId) {
        if (vehicleId != null) {
            viewModel.loadVehicles()
            // Wait for vehicles to load and find the one we're editing
            kotlinx.coroutines.delay(500)
            val vehicle = state.vehicles.find { it.id == vehicleId }
            vehicle?.let {
                name = it.name
                brand = it.brand
                model = it.model
                year = it.year.toString()
                category = it.category
                pricePerDay = it.pricePerDay.toString()
                description = it.description
                seats = it.seats.toString()
                transmission = it.transmission
                fuelType = it.fuelType
                mileage = it.mileage.toString()
                location = it.location
                licensePlate = it.licensePlate
                status = it.status
            }
        }
    }

    // Navigate back on success
    LaunchedEffect(state.operationSuccess) {
        if (state.operationSuccess) {
            kotlinx.coroutines.delay(1500)
            onNavigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) "Modifier le véhicule" else "Ajouter un véhicule") },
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
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    val vehicle = Vehicle(
                        id = vehicleId ?: "vehicle_${UUID.randomUUID()}",
                        name = name,
                        brand = brand,
                        model = model,
                        year = year.toIntOrNull() ?: 2024,
                        category = category,
                        pricePerDay = pricePerDay.toDoubleOrNull() ?: 0.0,
                        imageUrl = "https://via.placeholder.com/400x300?text=${brand}+${model}",
                        description = description,
                        seats = seats.toIntOrNull() ?: 5,
                        transmission = transmission,
                        fuelType = fuelType,
                        mileage = mileage.toDoubleOrNull() ?: 0.0,
                        features = listOf("Bluetooth", "Backup Camera", "Air Conditioning"),
                        rating = 4.5,
                        reviewCount = 0,
                        status = status,
                        location = location,
                        licensePlate = licensePlate
                    )

                    if (isEditMode) {
                        viewModel.updateVehicle(vehicle)
                    } else {
                        viewModel.addVehicle(vehicle)
                    }
                },
                icon = { Icon(Icons.Default.Save, contentDescription = null) },
                text = { Text(if (isEditMode) "Enregistrer" else "Ajouter") },
                containerColor = MaterialTheme.colorScheme.primary,
                expanded = true
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Success/Error Messages
            if (state.operationSuccess && state.operationMessage != null) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = androidx.compose.ui.graphics.Color(0xFF4CAF50).copy(alpha = 0.1f)
                    )
                ) {
                    Text(
                        text = state.operationMessage!!,
                        modifier = Modifier.padding(16.dp),
                        color = androidx.compose.ui.graphics.Color(0xFF4CAF50)
                    )
                }
            }

            if (state.error != null) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = state.error!!,
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            // Basic Information
            Text(
                text = "Informations de base",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nom complet du véhicule") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = brand,
                    onValueChange = { brand = it },
                    label = { Text("Marque") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )

                OutlinedTextField(
                    value = model,
                    onValueChange = { model = it },
                    label = { Text("Modèle") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = year,
                    onValueChange = { year = it },
                    label = { Text("Année") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )

                // Category Dropdown
                ExposedDropdownMenuBox(
                    expanded = showCategoryMenu,
                    onExpandedChange = { showCategoryMenu = it },
                    modifier = Modifier.weight(1f)
                ) {
                    OutlinedTextField(
                        value = category,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Catégorie") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCategoryMenu) },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = showCategoryMenu,
                        onDismissRequest = { showCategoryMenu = false }
                    ) {
                        listOf("Sedan", "SUV", "Compact", "Luxury", "Sports", "Economy").forEach { cat ->
                            DropdownMenuItem(
                                text = { Text(cat) },
                                onClick = {
                                    category = cat
                                    showCategoryMenu = false
                                }
                            )
                        }
                    }
                }
            }

            OutlinedTextField(
                value = pricePerDay,
                onValueChange = { pricePerDay = it },
                label = { Text("Prix par jour (€)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )

            // Technical Details
            Text(
                text = "Détails techniques",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = seats,
                    onValueChange = { seats = it },
                    label = { Text("Nombre de places") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )

                // Transmission Dropdown
                ExposedDropdownMenuBox(
                    expanded = showTransmissionMenu,
                    onExpandedChange = { showTransmissionMenu = it },
                    modifier = Modifier.weight(1f)
                ) {
                    OutlinedTextField(
                        value = transmission,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Transmission") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showTransmissionMenu) },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = showTransmissionMenu,
                        onDismissRequest = { showTransmissionMenu = false }
                    ) {
                        listOf("Automatic", "Manual").forEach { trans ->
                            DropdownMenuItem(
                                text = { Text(trans) },
                                onClick = {
                                    transmission = trans
                                    showTransmissionMenu = false
                                }
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Fuel Type Dropdown
                ExposedDropdownMenuBox(
                    expanded = showFuelMenu,
                    onExpandedChange = { showFuelMenu = it },
                    modifier = Modifier.weight(1f)
                ) {
                    OutlinedTextField(
                        value = fuelType,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Carburant") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showFuelMenu) },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = showFuelMenu,
                        onDismissRequest = { showFuelMenu = false }
                    ) {
                        listOf("Gasoline", "Diesel", "Electric", "Hybrid").forEach { fuel ->
                            DropdownMenuItem(
                                text = { Text(fuel) },
                                onClick = {
                                    fuelType = fuel
                                    showFuelMenu = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = mileage,
                    onValueChange = { mileage = it },
                    label = { Text("Kilométrage") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
            }

            // Location & Status
            Text(
                text = "Localisation et statut",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Localisation") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = licensePlate,
                onValueChange = { licensePlate = it },
                label = { Text("Plaque d'immatriculation") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Status Dropdown
            ExposedDropdownMenuBox(
                expanded = showStatusMenu,
                onExpandedChange = { showStatusMenu = it }
            ) {
                OutlinedTextField(
                    value = when (status) {
                        VehicleStatus.AVAILABLE -> "Disponible"
                        VehicleStatus.RENTED -> "Loué"
                        VehicleStatus.MAINTENANCE -> "Maintenance"
                    },
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Statut") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showStatusMenu) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = showStatusMenu,
                    onDismissRequest = { showStatusMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Disponible") },
                        onClick = {
                            status = VehicleStatus.AVAILABLE
                            showStatusMenu = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Loué") },
                        onClick = {
                            status = VehicleStatus.RENTED
                            showStatusMenu = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Maintenance") },
                        onClick = {
                            status = VehicleStatus.MAINTENANCE
                            showStatusMenu = false
                        }
                    )
                }
            }

            // Description
            Text(
                text = "Description",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description du véhicule") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                maxLines = 5
            )

            // Padding for FAB
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

