# Application de Gestion des Patients - JavaFX

Cette application desktop permet de gérer les patients et leurs consultations médicales. Elle a été développée en JavaFX et utilise BootstrapFX pour le style.

## Fonctionnalités

- **Ajouter, modifier, supprimer un patient**
- **Rechercher un patient par nom ou prénom**
- **Ajouter, modifier, supprimer une consultation**
- **Rechercher une consultation par patient**

## Prérequis

- Java 11 ou supérieur
- Maven
- MySQL (base de données `java-fx`)

## Installation

1. **Cloner le projet :**
   ```sh
   git clone <url-du-dépôt>
   cd TP-gestion-des-patients
   ```
2. **Configurer la base de données :**
   - Créez la base `java-fx` dans MySQL.
   - Ajoutez les tables `PATIENTS` et `CONSULTATION` selon le modèle utilisé dans le code.

3. **Compiler et lancer l'application :**
   ```sh
   mvn clean javafx:run
   ```

## Utilisation

### Interface principale

<img src="img/1.png">
<img src="img/2.png">

### Gestion des Patients

- **Ajouter un patient :**
  <img src="img/3.png">

- **Modifier un patient :**
  1. Sélectionnez le patient à modifier.
     <img src="img/4.png">
  2. Modifiez les champs souhaités et cliquez sur "Modifier".
     <img src="img/5.png">

- **Supprimer un patient :**
  1. Sélectionnez le patient à supprimer.
     <img src="img/6.png">
  2. Cliquez sur "Supprimer".
     <img src="img/7.png">

- **Rechercher un patient :**
  <img src="img/13.png">

### Gestion des Consultations

- **Ajouter une consultation :**
  <img src="img/8.png">

- **Modifier une consultation :**
  1. Sélectionnez la consultation à modifier.
     <img src="img/9.png">
  2. Cliquez sur "Modifier".
     <img src="img/10.png">

- **Supprimer une consultation :**
  1. Sélectionnez la consultation à supprimer.
     <img src="img/10.png">
  2. Cliquez sur "Supprimer".
     <img src="img/11.png">

- **Rechercher une consultation :**
  <img src="img/12.png">
