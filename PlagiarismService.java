package com.plagiarism;

import java.io.*;
import java.sql.*;
import java.util.*;

public class PlagiarismService {
    public String readFile(String path) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(path));
        StringBuilder sb = new StringBuilder();
        String line;

        while((line = br.readLine()) != null) {
            sb.append(line).append(" ");
        }

        br.close();
        return sb.toString().replaceAll("[^a-zA-Z ]", "").toLowerCase();
    }

    public double calculateSimilarity(String text1, String text2) {
        Set<String> set1 = new HashSet<>(Arrays.asList(text1.split(" ")));
        Set<String> set2 = new HashSet<>(Arrays.asList(text2.split(" ")));

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        if (union.size() == 0) return 0;
        return ((double) intersection.size() / union.size()) * 100;
    }

    public void saveToDatabase(String fileName, String content, double percentage) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO documents(filename, content, plagiarism_percentage) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, fileName);
        ps.setString(2, content);
        ps.setDouble(3, percentage);

        ps.executeUpdate();
        con.close();
    }

    public List<Document> getAllDocuments() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM documents");
        List<Document> documents = new ArrayList<>();
        while(rs.next()) {
            Document doc = new Document(
                    rs.getString("filename"),
                    rs.getString("content"),
                    rs.getDouble("plagiarism_percentage")
            );
            documents.add(doc);
        }
        con.close();
        return documents;
    }
}