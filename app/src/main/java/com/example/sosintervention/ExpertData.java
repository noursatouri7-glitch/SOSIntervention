package com.example.sosintervention;

import java.util.ArrayList;

public class ExpertData {

    // Methode bech n7adhrou liste feha 12 experts
    public static ArrayList<Expert> getExperts() {
        // Na3mlou liste fergha bech n7ottou feha les experts
        ArrayList<Expert> experts = new ArrayList<>();
        // Les experts mta3 plomberie
        experts.add(new Expert(
                "Ahmed Ben Ali", "Plombier",
                35, "00000001", "ahmed@example.com",
                36.8065, 10.1815, true, R.drawable.ic_plombier));
        experts.add(new Expert(
                "Mohamed Trabelsi", "Plombier",
                65, "00000002", "mohamed@example.com",
                36.8180, 10.1660, false, R.drawable.ic_plombier));
        // Les experts mta3 serrurerie
        experts.add(new Expert(
                "Sami Mansouri", "Serrurier",
                45, "00000003", "sami@example.com",
                36.8625, 10.1956, true, R.drawable.ic_serrurier));
        experts.add(new Expert(
                "Karim Ayari", "Serrurier",
                55, "00000004", "karim@example.com",
                36.8400, 10.1530, false, R.drawable.ic_serrurier));
        // Les experts li ysall7ou les machines a cafe
        experts.add(new Expert(
                "Yassine Gharbi", "Réparateur machine à café",
                40, "00000005", "yassine@example.com",
                36.8500, 10.2100, true, R.drawable.ic_cafe));
        experts.add(new Expert(
                "Walid Jaziri", "Réparateur machine à café",
                30, "00000006", "walid@example.com",
                36.7900, 10.1800, false, R.drawable.ic_cafe));
        // Les experts mta3 telecom
        experts.add(new Expert(
                "Amine Hamdi", "Réparateur Telecom",
                50, "00000007", "amine@example.com",
                36.8300, 10.2300, true, R.drawable.ic_telecom));
        experts.add(new Expert(
                "Mehdi Saidi", "Réparateur Telecom",
                50, "00000008", "mehdi@example.com",
                36.8700, 10.1700, false, R.drawable.ic_telecom));
        // Les experts li ye5dmou fel electricite
        experts.add(new Expert(
                "Hatem Ben Salem", "Électricien",
                60, "00000009", "hatem@example.com",
                36.8100, 10.1400, true, R.drawable.ic_electricien));
        experts.add(new Expert(
                "Fares Khelifi", "Électricien",
                70, "00000010", "fares@example.com",
                36.8200, 10.2600, false, R.drawable.ic_electricien));
        // Les experts li ysall7ou les climatiseurs
        experts.add(new Expert(
                "Anis Bouazizi", "Climatisation",
                45, "00000011", "anis@example.com",
                36.8900, 10.1900, true, R.drawable.ic_climatisation));

        experts.add(new Expert(
                "Seif Chaabane", "Climatisation",
                80, "00000012", "seif@example.com",
                36.8000, 10.2200, false, R.drawable.ic_climatisation));
        // Nraj3ou liste kemla mta3 les experts
        return experts;
    }
}
