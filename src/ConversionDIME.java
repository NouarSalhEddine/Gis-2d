import java.io.*;
import java.util.*;

public class ConversionDIME {
    public static void maine(String[] args) {
        // Chemin du fichier d'entrée et des fichiers de sortie
        String inputFilePath = "C:\\Users\\windows\\IdeaProjects\\TpSig01\\src\\coord.txt";
        String nodesFilePath = "C:\\Users\\windows\\IdeaProjects\\TpSig01\\src\\nodes.txt";
        String edgesFilePath = "C:\\Users\\windows\\IdeaProjects\\TpSig01\\src\\edges.txt";

        try {
            convertToDime(inputFilePath, nodesFilePath, edgesFilePath);
            System.out.println("Conversion terminée avec succès !");
        } catch (IOException e) {
            System.out.println("Erreur lors de la conversion : " + e.getMessage());
        }
    }

    public static void convertToDime(String inputFilePath, String nodesFilePath, String edgesFilePath) throws IOException {
        // Utilisation de Map pour les nœuds avec un ID unique et List pour les arêtes
        Map<String, Integer> nodes = new LinkedHashMap<>(); // Pour stocker les nœuds avec des IDs uniques
        List<String> edges = new ArrayList<>(); // Pour stocker les arêtes
        int nodeIdCounter = 1; // Compteur pour l'ID des nœuds
        int edgeIdCounter = 1; // Compteur pour l'ID des arêtes

        // Lecture du fichier d'entrée
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFilePath))) {
            String line;
            Integer previousNodeId = null;

            while ((line = reader.readLine()) != null) {
                // Ignorer les lignes vides
                if (line.trim().isEmpty()) continue;

                // Séparer les coordonnées x et y
                String[] coordinates = line.split(",");
                int x = Integer.parseInt(coordinates[0].trim());
                int y = Integer.parseInt(coordinates[1].trim());

                // Arrêter la lecture si on rencontre "-1, -1"
                if (x == -1 && y == -1) break;

                // Formater le nœud comme "x,y" pour utilisation dans la Map
                String currentNode = x + "," + y;

                // Si le nœud n'existe pas encore, l'ajouter avec un nouvel ID
                nodes.putIfAbsent(currentNode, nodeIdCounter++);

                // Obtenir l'ID du nœud actuel
                int currentNodeId = nodes.get(currentNode);

                // Si un nœud précédent existe, créer une arête entre le nœud précédent et le nœud actuel
                if (previousNodeId != null) {
                    // Zones gauche et droite : ici, elles sont arbitraires pour l'exemple
                    String leftZone = "0"; // Zone fictive
                    String rightZone = "1"; // Zone fictive
                    edges.add(edgeIdCounter++ + "," + previousNodeId + "," + currentNodeId + "," + leftZone + "," + rightZone);
                }

                // Mettre à jour le nœud précédent pour la prochaine itération
                previousNodeId = currentNodeId;
            }
        }

        // Écriture du fichier de nœuds
        try (BufferedWriter nodeWriter = new BufferedWriter(new FileWriter(nodesFilePath))) {
            for (Map.Entry<String, Integer> entry : nodes.entrySet()) {
                String[] coordinates = entry.getKey().split(",");
                int nodeId = entry.getValue();
                int x = Integer.parseInt(coordinates[0]);
                int y = Integer.parseInt(coordinates[1]);
                nodeWriter.write(nodeId + "," + x + "," + y);
                nodeWriter.newLine();
            }
        }

        // Écriture du fichier d'arêtes
        try (BufferedWriter edgeWriter = new BufferedWriter(new FileWriter(edgesFilePath))) {
            for (String edge : edges) {
                edgeWriter.write(edge);
                edgeWriter.newLine();
            }
        }
    }
}
