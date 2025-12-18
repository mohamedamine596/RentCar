# 🎯 GUIDE RAPIDE - Résolution du Problème de Connexion

## ⚡ SOLUTION RAPIDE

### Les BONS identifiants (à copier-coller):

**Client:**
```
demo@customer.com
password123
```

**Personnel:**
```
demo@staff.com
password123
```

**Admin:**
```
demo@admin.com
password123
```

⚠️ **ATTENTION**: 
- Ce n'est PAS `customer@rentcar.com`
- C'est bien `demo@customer.com`
- Le mot de passe doit être exactement `password123`

---

## 📱 Comment voir les erreurs

### Dans Android Studio:

1. **Ouvrez Logcat** (onglet en bas de l'écran)

2. **Filtrez les logs**: 
   - Dans la barre de recherche Logcat, tapez: `MockDataService`

3. **Essayez de vous connecter** dans l'app

4. **Regardez les messages**:
   - ✅ **Message de succès**: `Login successful for: John Doe (CUSTOMER)`
   - ❌ **Erreur email**: `User not found for email`
   - ❌ **Erreur mdp**: `Invalid password for email`

---

## 🔧 Si ça ne marche toujours pas

### Étape 1: Réinstaller l'app

1. Supprimez l'app de votre émulateur/téléphone
2. Dans Android Studio, cliquez sur **Run > Run 'app'**
3. Réessayez la connexion

### Étape 2: Vérifier que Hilt fonctionne

L'app doit afficher ces logs au démarrage:
```
RentCarApplication: App started
```

Si ce n'est pas le cas, le problème vient de Hilt.

### Étape 3: Vérifier la base de données

Les utilisateurs sont créés dans le fichier:
`MockDataService.kt` lignes 19-48

Vérifiez que vous voyez bien:
```kotlin
mockUsers["demo@customer.com"] = UserDto(...)
```

---

## 💡 Explication du Problème

Votre confusion vient probablement de:

1. ❌ **FAUX identifiant**: `customer@rentcar.com`
2. ✅ **VRAI identifiant**: `demo@customer.com`

Les utilisateurs mockés ont été créés avec le préfixe `demo@` et non juste `customer@`.

---

## 📋 Checklist de Débogage

- [ ] J'ai bien tapé `demo@customer.com` (pas `customer@...`)
- [ ] Le mot de passe est `password123` (tout en minuscules)
- [ ] J'ai ouvert Logcat dans Android Studio
- [ ] Je vois les logs "=== LOGIN ATTEMPT ===" quand je clique sur Login
- [ ] L'app est bien réinstallée (dernière version)
- [ ] Je n'ai pas de message d'erreur rouge dans Logcat

---

## 🎬 Test Complet

1. **Démarrez l'app**
2. **Skip onboarding** (cliquez "Skip")
3. **Sur l'écran de connexion**:
   - Email: `demo@customer.com`
   - Password: `password123`
   - Cliquez "Login"
4. **Regardez Logcat** - vous devez voir:
   ```
   MockDataService: Email: demo@customer.com
   MockDataService: Login successful for: John Doe
   LoginViewModel: Login success! User: John
   ```
5. **Résultat**: Vous êtes redirigé vers l'écran Customer Home

---

## 🆘 Dernière Solution

Si RIEN ne fonctionne:

1. **Copiez exactement ces logs de Logcat** quand vous essayez de vous connecter
2. **Partagez-les** - je pourrai voir exactement où ça bloque
3. Cherchez les messages contenant:
   - `MockDataService`
   - `LoginViewModel`
   - `ERROR`

---

**Note**: L'application a été recompilée avec des logs de débogage très détaillés. Chaque étape de la connexion est maintenant tracée dans Logcat.

