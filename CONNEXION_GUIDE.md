# Guide de Connexion - Application RentCar

## 🔑 Identifiants de Démonstration

### Client (Customer)
- **Email**: `demo@customer.com`
- **Mot de passe**: `password123`
- **Rôle**: CUSTOMER (accès au module client)

### Personnel (Staff)
- **Email**: `demo@staff.com`
- **Mot de passe**: `password123`
- **Rôle**: STAFF (accès au tableau de bord du personnel)

### Administrateur (Admin)
- **Email**: `demo@admin.com`
- **Mot de passe**: `password123`
- **Rôle**: ADMIN (accès au panneau d'administration)

---

## 🐛 Débogage des Erreurs de Connexion

### Problème: L'application plante ou affiche une erreur

#### Solution 1: Vérifiez que le projet est bien synchronisé
1. Ouvrez Android Studio
2. Cliquez sur **File > Sync Project with Gradle Files**
3. Attendez la fin de la synchronisation
4. Relancez l'application

#### Solution 2: Nettoyez et recompilez
```bash
cd C:\Users\amine\AndroidStudioProjects\RentCar
.\gradlew clean
.\gradlew assembleDebug
```

#### Solution 3: Vérifiez les logs Logcat
1. Dans Android Studio, ouvrez **Logcat** (en bas)
2. Filtrez par: `LoginViewModel` ou `MockDataService`
3. Recherchez les erreurs en rouge
4. Partagez les logs pour diagnostic

### Problème: "Invalid credentials" même avec les bons identifiants

**Cause possible**: Le `MockDataService` n'est pas injecté correctement

**Solution**: Vérifiez que l'application utilise bien Hilt:
- Le fichier `AndroidManifest.xml` doit avoir `android:name=".RentCarApplication"`
- La classe `RentCarApplication` doit avoir l'annotation `@HiltAndroidApp`

### Problème: L'écran de connexion ne répond pas

**Cause possible**: ViewModel non initialisé

**Solution**: Assurez-vous que:
1. Le `LoginViewModel` est annoté avec `@HiltViewModel`
2. L'écran utilise `hiltViewModel()` pour obtenir l'instance
3. La navigation est correctement configurée

---

## 📱 Test de l'Application

### Étape par Étape
1. **Lancez l'application**
   - Écran splash (2 secondes)
   - Écran onboarding (3 pages) - cliquez sur "Next" ou "Skip"
   
2. **Écran de connexion**
   - Entrez: `demo@customer.com`
   - Mot de passe: `password123`
   - Cliquez sur "Login"

3. **Résultat attendu**:
   - Indicateur de chargement pendant 1 seconde
   - Redirection vers Customer Home Screen
   - Affichage des véhicules vedettes

### Si ça ne fonctionne pas:
- Vérifiez que vous avez bien entré `demo@customer.com` (pas `customer@rentcar.com`)
- Le mot de passe doit être exactement `password123` (sensible à la casse)
- Regardez les logs dans Logcat pour voir les erreurs

---

## 🔧 Fichiers Importants

- **MockDataService**: `app/src/main/java/com/example/rentcar/data/remote/mock/MockDataService.kt`
  - Contient les utilisateurs mockés
  - Ligne 19-48: Définition des utilisateurs demo

- **LoginViewModel**: `app/src/main/java/com/example/rentcar/presentation/auth/login/LoginViewModel.kt`
  - Gère la logique de connexion
  - Ligne 48-76: Fonction login()

- **AuthRepository**: `app/src/main/java/com/example/rentcar/data/repository/AuthRepositoryImpl.kt`
  - Interface entre ViewModel et MockDataService
  - Ligne 26-49: Logique de connexion

---

## 📞 Support

Si le problème persiste:
1. Partagez les logs Logcat
2. Décrivez l'erreur exacte que vous voyez
3. Indiquez à quelle étape ça bloque

