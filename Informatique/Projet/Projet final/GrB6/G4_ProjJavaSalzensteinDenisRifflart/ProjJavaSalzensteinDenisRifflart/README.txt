1. Ouvrir un terminal (PowerShell si Windows)

2. Accéder au dossier du projet avec cd   …/ProjJavaSalzensteinDenisRifflart

3. Entrer pour compiler sur Windows : javac -d . -cp .\exp4j-0.4.8.jar app/*.java
3.bis Entrer pour compiler sur Unix : javac -d . -cp ./exp4j-0.4.8.jar app/*.java

4. Entrer pour exécuter sur Windows : java -cp ".;exp4j-0.4.8.jar" app.JeuPrincipal
4.bis Entrer pour exécuter sur Unix : java -cp ".:exp4j-0.4.8.jar" app.JeuPrincipal