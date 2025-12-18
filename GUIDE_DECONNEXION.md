# 🔓 Guide de Déconnexion - RentCar

## ✅ Problème Résolu !

La fonctionnalité de déconnexion a été implémentée avec succès.

---

## 📱 Comment se déconnecter

### Méthode Rapide:

1. **Ouvrez l'application** (connectez-vous avec `demo@customer.com` / `password123`)

2. **Accédez à votre profil** :
   - Depuis l'écran d'accueil (Home), cliquez sur l'icône **👤 Profile** dans la barre en bas de l'écran
   - OU cliquez sur l'icône **Account Circle** en haut à droite

3. **Cliquez sur le bouton rouge "Se déconnecter"** en bas de l'écran

4. **Confirmez la déconnexion** dans la boîte de dialogue qui s'affiche

5. ✅ **Vous êtes redirigé vers l'écran de connexion !**

---

## 🎨 Ce qui a été ajouté

### 1. Écran de Profil Complet (`ProfileScreen.kt`)

L'écran de profil affiche maintenant :
- ✅ **Avatar utilisateur** avec initiales
- ✅ **Nom complet** de l'utilisateur
- ✅ **Email** de l'utilisateur
- ✅ **Badge du rôle** (CUSTOMER, STAFF, ADMIN)
- ✅ **Options de compte** (Modifier le profil, changer le mot de passe, etc.)
- ✅ **Bouton de déconnexion** avec confirmation

### 2. ViewModel (`ProfileViewModel.kt`)

Le ViewModel gère :
- ✅ **Chargement des données utilisateur** depuis le repository
- ✅ **Processus de déconnexion** avec gestion des états (loading, success, error)
- ✅ **Gestion des erreurs** avec messages appropriés

### 3. Fonctionnalité Backend

La déconnexion effectue :
- ✅ **Suppression du token d'authentification** (PreferencesManager)
- ✅ **Suppression de l'ID utilisateur** stocké localement
- ✅ **Suppression du rôle utilisateur** 
- ✅ **Nettoyage du cache local** (UserDao)
- ✅ **Redirection vers l'écran de connexion**

---

## 🔍 Détails Techniques

### Fichiers Créés:
```
app/src/main/java/com/example/rentcar/presentation/customer/profile/
├── ProfileScreen.kt          (Interface utilisateur)
└── ProfileViewModel.kt       (Logique métier)
```

### Fichiers Modifiés:
```
app/src/main/java/com/example/rentcar/presentation/navigation/
└── RentCarNavGraph.kt        (Import du ProfileScreen réel)
```

### Architecture:
```
ProfileScreen (UI)
    ↓
ProfileViewModel
    ↓
AuthRepository
    ↓
PreferencesManager + UserDao (Data Layer)
```

---

## 🧪 Test de la Déconnexion

### Scénario de Test:

1. **Connexion**:
   ```
   Email: demo@customer.com
   Password: password123
   ```

2. **Navigation vers le Profil**:
   - Cliquez sur l'icône Profile (👤) dans la barre de navigation

3. **Vérifier les informations affichées**:
   - Nom: John Doe
   - Email: demo@customer.com
   - Rôle: CUSTOMER

4. **Déconnexion**:
   - Cliquez sur "Se déconnecter"
   - Confirmez dans la boîte de dialogue
   - Vérifiez que vous êtes redirigé vers l'écran de connexion

5. **Vérification de la déconnexion**:
   - Fermez et rouvrez l'app
   - Vous devriez être sur l'écran de connexion (pas auto-connecté)

---

## 🎯 Navigation vers le Profil

Il y a **2 façons** d'accéder à l'écran de profil :

### Option 1: Depuis la barre de navigation (en bas)
- Icône: **👤 Profile**
- Position: Dernier élément à droite

### Option 2: Depuis le header (en haut)
- Icône: **Account Circle** (rond avec personne)
- Position: En haut à droite de l'écran d'accueil

---

## 🚨 Résolution de Problèmes

### La déconnexion ne fonctionne pas ?

1. **Vérifiez les logs dans Logcat** :
   ```
   Filtre: ProfileViewModel
   ```

2. **Messages attendus** :
   ```
   ProfileViewModel: Logout initiated
   AuthRepository: Clearing auth data
   ProfileViewModel: Logout successful
   ```

3. **Si vous voyez une erreur** :
   - Copiez le message d'erreur complet
   - Partagez-le pour investigation

### L'écran de profil ne s'affiche pas ?

1. **Vérifiez que l'app est recompilée** :
   ```powershell
   .\gradlew clean assembleDebug
   ```

2. **Réinstallez l'application** complètement

3. **Vérifiez les logs de navigation** dans Logcat

---

## 📊 États de l'UI

L'écran de profil gère plusieurs états :

| État | Affichage |
|------|-----------|
| **Loading** | Spinner de chargement avec overlay |
| **Loaded** | Informations utilisateur + menu |
| **Logging Out** | Bouton désactivé avec spinner |
| **Logout Success** | Redirection automatique |
| **Error** | Message d'erreur (avec possibilité de réessayer) |

---

## 🎨 Design de l'Écran

L'écran de profil est organisé en sections :

1. **Header Card** (Carte d'en-tête)
   - Avatar circulaire
   - Nom + Email
   - Badge du rôle

2. **Section Compte**
   - Modifier le profil
   - Changer le mot de passe
   - Numéro de téléphone

3. **Section Préférences**
   - Notifications
   - Paramètres

4. **Section Support**
   - À propos
   - Nous contacter

5. **Bouton de Déconnexion**
   - Bouton rouge proéminent
   - Confirmation avant déconnexion

---

## ✨ Fonctionnalités Futures (à implémenter)

Les éléments suivants sont préparés mais pas encore implémentés :

- [ ] Modifier le profil
- [ ] Changer le mot de passe
- [ ] Gérer les notifications
- [ ] Paramètres de l'application
- [ ] Page À propos
- [ ] Formulaire de contact

---

## 🔐 Sécurité

La déconnexion est sécurisée :

✅ **Toutes les données sensibles sont supprimées** :
- Token d'authentification
- ID utilisateur
- Rôle utilisateur
- Cache local des données utilisateur

✅ **Confirmation utilisateur requise** :
- Boîte de dialogue avant la déconnexion
- Évite les déconnexions accidentelles

✅ **Navigation sécurisée** :
- Impossible de revenir en arrière après déconnexion
- Stack de navigation nettoyé (popUpTo avec inclusive = true)

---

## 📝 Notes pour les Développeurs

### Réutilisation du Code

Le `ProfileViewModel` peut être étendu pour :
- Modifier les informations utilisateur
- Gérer les préférences
- Upload d'avatar
- Etc.

### Navigation

La navigation utilise un pattern sécurisé :
```kotlin
onLogout = {
    navController.navigate(Screen.Login.route) {
        popUpTo(0) { inclusive = true }
    }
}
```
Cela garantit que l'utilisateur ne peut pas revenir en arrière après déconnexion.

---

## ✅ Checklist Finale

- [x] ProfileViewModel créé avec gestion de la déconnexion
- [x] ProfileScreen créé avec UI complète
- [x] Navigation mise à jour pour utiliser le vrai ProfileScreen
- [x] Import ajouté dans RentCarNavGraph.kt
- [x] Compilation réussie sans erreurs
- [x] Gestion des états (Loading, Success, Error)
- [x] Confirmation de déconnexion implémentée
- [x] Redirection sécurisée vers Login
- [x] Nettoyage complet des données utilisateur

---

**✨ La déconnexion fonctionne maintenant parfaitement ! ✨**

Connectez-vous, naviguez vers le profil, et cliquez sur "Se déconnecter" pour tester.

