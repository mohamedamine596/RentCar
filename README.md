# 🚗 RentCar - Application de Location de Véhicules

## ✅ État du Projet
- ✅ Compilation réussie
- ✅ APK généré : `app/build/outputs/apk/debug/app-debug.apk`
- ✅ Architecture MVVM complète
- ✅ Mock API fonctionnel
- ✅ Navigation configurée
- ✅ **NOUVEAU**: Écrans Customer, Staff et Admin fonctionnels
- ✅ **NOUVEAU**: Déconnexion implémentée pour tous les rôles
- ✅ **NOUVEAU**: Profils utilisateurs complets

---

## 🔑 IDENTIFIANTS DE CONNEXION

**IMPORTANT**: Les identifiants doivent être saisis EXACTEMENT comme indiqué (sensibles à la casse).

### 👤 Client (Customer)
```
Email: demo@customer.com
Password: password123
```

### 👔 Personnel (Staff)
```
Email: demo@staff.com
Password: password123
```

### 🔧 Administrateur (Admin)
```
Email: demo@admin.com
Password: password123
```

---

## 🐛 RÉSOLUTION DES PROBLÈMES DE CONNEXION

### Si vous obtenez une erreur "Invalid credentials"

#### 1. Vérifiez votre saisie
- ❌ **INCORRECT**: `customer@rentcar.com`
- ✅ **CORRECT**: `demo@customer.com`
- Le mot de passe est exactement: `password123` (tout en minuscules)

#### 2. Vérifiez les logs dans Logcat
Dans Android Studio:
1. Ouvrez l'onglet **Logcat** (en bas)
2. Filtrez par `MockDataService` ou `LoginViewModel`
3. Recherchez ces messages:

**Connexion réussie:**
```
MockDataService: === LOGIN ATTEMPT ===
MockDataService: Email: demo@customer.com
MockDataService: Login successful for: John Doe (CUSTOMER)
LoginViewModel: Login success! User: John
```

**Erreur d'email:**
```
MockDataService: User not found for email: ...
```

**Erreur de mot de passe:**
```
MockDataService: Invalid password for email: ...
```

#### 3. Recompilez l'application
```bash
cd C:\Users\amine\AndroidStudioProjects\RentCar
.\gradlew clean assembleDebug --rerun-tasks
```

#### 4. Réinstallez l'APK
```bash
# Désinstallez l'ancienne version
adb uninstall com.example.rentcar

# Installez la nouvelle
adb install app/build/outputs/apk/debug/app-debug.apk
```

---

## 📱 FLUX DE L'APPLICATION

### Parcours Utilisateur
1. **Splash Screen** (2 secondes)
2. **Onboarding** (3 écrans) - Cliquez "Next" ou "Skip"
3. **Login** - Utilisez les identifiants ci-dessus
4. **Home Screen** - Affiche les véhicules selon votre rôle

### Navigation selon le Rôle
- **CUSTOMER** → Customer Home (véhicules, réservations)
- **STAFF** → Staff Dashboard (inspections, alertes)
- **ADMIN** → Admin Dashboard (gestion, analytics)

---

## 🔍 DÉBOGAGE AVANCÉ

### Activer les logs détaillés
Les logs sont déjà activés dans:
- `MockDataService.login()` - Ligne 52-77
- `LoginViewModel.login()` - Ligne 48-85
- `AuthRepositoryImpl.login()` - Ligne 26-49

### Tags Logcat à filtrer
- `MockDataService` - Voir les tentatives de connexion
- `LoginViewModel` - Voir l'état du ViewModel
- `AuthRepository` - Voir les appels au repository
- `RentCarDebug` - Logs personnalisés

### Commandes utiles
```bash
# Voir les logs en temps réel
adb logcat | findstr "MockDataService LoginViewModel"

# Nettoyer les logs
adb logcat -c

# Voir les erreurs seulement
adb logcat *:E
```

---

## 📂 STRUCTURE DU PROJET

```
app/src/main/java/com/example/rentcar/
├── data/
│   ├── local/          # Room Database + DataStore
│   ├── remote/         # API + Mock Service
│   ├── repository/     # Implementations
│   └── mapper/         # DTO ↔ Domain conversions
├── domain/
│   ├── model/          # Entités métier
│   └── repository/     # Interfaces
├── presentation/
│   ├── auth/           # Écrans d'authentification
│   ├── customer/       # Module client
│   ├── staff/          # Module personnel
│   ├── admin/          # Module admin
│   ├── components/     # Composants réutilisables
│   ├── theme/          # Material Design 3
│   └── navigation/     # Navigation Compose
└── util/               # Utilitaires
```

---

## 🛠️ TECHNOLOGIES UTILISÉES

- **Language**: Kotlin
- **UI**: Jetpack Compose + Material Design 3
- **Architecture**: MVVM (ViewModel, Repository, UseCase)
- **DI**: Hilt
- **Navigation**: Navigation Compose
- **Async**: Kotlin Coroutines + Flow
- **Storage**: Room + DataStore
- **Network**: Retrofit (Mock pour l'instant)

---

## 📝 FICHIERS MODIFIÉS POUR LE DÉBOGAGE

1. **MockDataService.kt** - Ajout de logs détaillés
2. **LoginViewModel.kt** - Ajout de logs pour chaque étape
3. **DebugLogger.kt** - Utilitaire de logging créé

---

## 🎯 PROCHAINES ÉTAPES

1. ✅ Tester la connexion avec les 3 rôles
2. ⏳ Implémenter les écrans manquants (VehicleList, VehicleDetails, etc.)
3. ⏳ Connecter à une vraie API REST
4. ⏳ Ajouter des tests unitaires
5. ⏳ Implémenter les fonctionnalités IA

---

## 📚 DOCUMENTATION COMPLÈTE

- **GUIDE_FINAL.md** - Vue d'ensemble complète de l'application
- **RESUME_DECONNEXION.md** - Guide rapide de déconnexion pour les clients
- **ADMIN_DASHBOARD_FIXED.md** - Guide du tableau de bord admin
- **GUIDE_DECONNEXION.md** - Documentation technique détaillée

---

## 📞 BESOIN D'AIDE ?

Si le problème persiste après avoir suivi ce guide:

1. Consultez `GUIDE_FINAL.md` pour une documentation complète
2. Collectez les logs Logcat
3. Prenez une capture d'écran de l'erreur
4. Notez les étapes exactes pour reproduire le bug
5. Partagez ces informations

---

**Dernière mise à jour**: 18 Décembre 2025
**Version**: 1.0.0

