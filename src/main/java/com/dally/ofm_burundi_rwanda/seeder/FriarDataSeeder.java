package com.dally.ofm_burundi_rwanda.seeder;

import com.dally.ofm_burundi_rwanda.entity.Friar;
import com.dally.ofm_burundi_rwanda.repository.FriarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
@Order(1)
public class FriarDataSeeder implements CommandLineRunner {

    private final FriarRepository friarRepository;

    @Autowired
    public FriarDataSeeder(FriarRepository friarRepository) {
        this.friarRepository = friarRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        System.out.println("Starting Friar data seeding...");

        try {
            // Clear existing data to allow re-seeding with duplicates by roleType
            if (friarRepository.count() > 0) {
                System.out.println("Clearing existing friar data to allow duplication by roleType...");
                friarRepository.deleteAll();
            }

            seedCustodyCouncil();
            seedCouncillors();
            seedAdministration();
            seedFormationTeam();
            seedCommissions();
            seedOtherFriars();
            seedNovices();

            System.out.println("Friar data seeding completed successfully. Total records: " + friarRepository.count());
            System.out.println("Note: Same friars may appear in multiple roles (roleType) as intended.");
        } catch (Exception e) {
            System.err.println("Error during seeding: " + e.getMessage());
            throw e;
        }
    }

    private void seedCustodyCouncil() {
        createFriar("Br. Twahirwa Theoneste", "/images/curia/2.jpg",
                "First Custos Autonomous Custody", "custos", 1,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Herménégilde Birushe", "/images/curia/3.jpg",
                "Custodial Vicar from 2024", "vicar", 1,
                Collections.singletonList("OFM - Burundi-Rwanda"));
    }

    private void seedCouncillors() {
        createFriar("Br. Innocent Harelimana", "/images/curia/4.jpg",
                "Custodial Councillors from 2024", "councillors", 1,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Nicodème Kibuzehose", "/images/curia/5.jpg",
                "Custodial Councillors from 2024", "councillors", 2,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Niyongabo Alexis", "/images/curia/6.jpg",
                "Custodial Councillors from 2024", "councillors", 3,
                Collections.singletonList("OFM - Burundi-Rwanda"));
    }

    private void seedAdministration() {
        seedSecretary();
        seedBursar();
        seedSecretariat();
    }

    private void seedSecretary() {
        createFriar("Br. Daicolas Nsabimana", "/images/curia/7.jpg",
                "Secretary from 2024", "secretary", 1,
                Arrays.asList(
                        "Secretary of the Custody",
                        "Responsible for official documentation and records",
                        "Coordinates administrative communications",
                        "Maintains custody archives and correspondence",
                        "OFM - Burundi-Rwanda"
                ));
    }

    private void seedBursar() {
        createFriar("Br. Jean Eric Mutabazi", "/images/curia/eric.png",
                "Bursar of Custody", "bursar", 1,
                Arrays.asList(
                        "Born in Rugongo Butaganzwa, Burundi: 15.11.1988",
                        "Diocese: Ruyigi",
                        "Noviciate: 01.08.2013",
                        "Temporary profession: 08.02.2014",
                        "Solemn profession: 14.05.2021",
                        "Diaconate ordination: 15.05.2021",
                        "Priestly ordination: 13.11.2021",
                        "Role: Manages financial affairs of the Custody",
                        "Oversees budgeting and financial planning",
                        "OFM - Burundi-Rwanda"
                ));
    }

    private void seedSecretariat() {
        createFriar("Br. Mathias Kule", "/images/curia/mathias.jpeg",
                "Member from 2024", "secretariat", 1,
                Arrays.asList(
                        "Secretariat Member",
                        "Assists with administrative duties",
                        "Supports documentation and record-keeping",
                        "Facilitates internal communications",
                        "OFM - Burundi-Rwanda"
                ));

        createFriar("Br. Nicodeme Kibuzehose", "/images/curia/nicodemo.jpeg",
                "Member from 2024", "secretariat", 2,
                Arrays.asList(
                        "Born in Rugabano – Burundi: 09/Oct/1954",
                        "Diocese: Gitega",
                        "Noviciate: 03/10.1982",
                        "Temporary profession: 07.10.1984",
                        "Solemn profession: 27.10.1987",
                        "Priestly ordination: 31.07.1982",
                        "Secretariat Member",
                        "Experienced in administrative support",
                        "OFM - Burundi-Rwanda"
                ));
    }

    private void seedFormationTeam() {
        createFriar("Br. Alexis Niyongabo", "/images/curia/alexis.jpeg",
                "Secretary Formation Studies", "formation", 1,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Augustin Maniragaba", "/images/curia/augustin.jpeg",
                "Formator Lusaka", "formation", 2,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Celestin Ntaganira", "/images/curia/celestin.png",
                "Formator Novitiate Mbarara", "formation", 3,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Jean de Dieu Sebyenda", "/images/curia/jado.jpeg",
                "Postulant Master Mwanza", "formation", 4,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Felicien Murego", "/images/curia/felecien.jpeg",
                "Coordinator Pastoral Care Vocations", "formation", 5,
                Collections.singletonList("OFM - Burundi-Rwanda"));
    }

    private void seedCommissions() {
        // Justice and Peace
        createFriar("Br. Philippe Nikiza", "/images/curia/philipe.jpeg",
                "Member", "justicePeace", 1,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Victor Nkundayezu", "/images/curia/victor.jpeg",
                "Member", "justicePeace", 2,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        // Pastoral Care
        createFriar("Br. Birushe Hermenegilde", "/images/curia/3.jpg",
                "Member", "pastoralCare", 1,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Florent Rugigana", "/images/curia/florent.jpeg",
                "Member", "pastoralCare", 2,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        // Safeguarding
        createFriar("Br. Innocent Harerimana", "/images/curia/4.jpg",
                "Coordinator", "safeguarding", 1,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Jean Claude Bakundukize", "/images/curia/jean-claude.jpeg",
                "Member", "safeguarding", 2,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        // OFS and Youfra
        createFriar("Br. Kizito Ngomanzungu", "/images/curia/kizito.jpeg",
                "Coordinator OFS & Poor Clares Rwanda", "ofsYoufra", 1,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Noel Habimana", "/images/curia/noel.jpeg",
                "For Youfra", "ofsYoufra", 2,
                Collections.singletonList("OFM - Burundi-Rwanda"));

        createFriar("Br. Emmanuel Bizimana", "/images/curia/izimana.jpeg",
                "For Youfra Rwanda", "ofsYoufra", 3,
                Collections.singletonList("OFM - Burundi-Rwanda"));
    }

    private void seedOtherFriars() {
        // Friars with detailed information
        createFriar("Br. Aimable Bizimungu", "/images/curia/aimableb.png",
                "First Custos Autonomous Custody", "other", 1,
                Arrays.asList(
                        "Born in Kinihira – Rwanda",
                        "Diocese: Kabgayi – on 01.10.1964",
                        "Noviciate: 06.09.1990",
                        "Temporary profession: 15.07.1992",
                        "Solemn profession: 13.09.1998",
                        "Diaconate ordination: 25.11.2012",
                        "Priestly ordination: 07.07.2013"
                ));

        createFriar("Br. Anicet Nahishakiye", "/images/curia/anicet.png",
                "Custodial Vicar from 2024", "other", 2,
                Arrays.asList(
                        "Born in Mubavu-Bweru (Burundi): 20.4.1991",
                        "Diocese: Ruyigi",
                        "Novitiate: 14.7.2016",
                        "Temporary profession: 15.7.2017",
                        "Solemn profession: 05.10.2024"
                ));

        createFriar("Br. Aphrodis Rumanyika", "/images/curia/aphrodis.png",
                "Custodial Councillors from 2024", "other", 3,
                Arrays.asList(
                        "Born in Rwanda: 1977",
                        "Diocese: Butare",
                        "Noviciate: 2006",
                        "Temporary profession: 2007",
                        "Solemn profession: 2014",
                        "Diaconate ordination: 2014",
                        "Priestly ordination: 2015"
                ));

        createFriar("Br. Augustin Maniragaba", "/images/curia/augustin.jpeg",
                "Formator Lusaka", "other", 4,
                Arrays.asList(
                        "Born in Gakenye-Nemba/ Rwanda: 26.07.1967",
                        "Diocese: Ruhengeri",
                        "Noviciate: 17.09.1994",
                        "Temporary profession: 13.06.1996",
                        "Solemn profession: 20.07.2002",
                        "Diaconate ordination: 13.07.2003",
                        "Priestly ordination: 01.05.2004"
                ));

        createFriar("Br. Benoit Ndayizeye", "/images/curia/benoit.png",
                "Custodial Councillors from 2024", "other", 5,
                Arrays.asList(
                        "Born in Giheta – Burundi: 01.01.1980",
                        "Diocese: Gitega",
                        "Temporary profession: 15.08.2007",
                        "Solemn profession: 22.05.2014",
                        "Diaconate ordination: 2014",
                        "Priestly ordination: 30.05.2015"
                ));

        createFriar("Br. Celestin Ntaganira", "/images/curia/celestin.png",
                "Formator Novitiate Mbarara", "other", 6,
                Arrays.asList(
                        "Born in Rwanda: 25.07.1984",
                        "Diocese: Butare",
                        "Noviciate: 31.07.2009",
                        "Temporary profession: 1.08.2010",
                        "Solemn Profession: 11.06.2017",
                        "Diaconate Ordination: 12.08.2017",
                        "Priestly Ordination: 25.08.2018"
                ));

        createFriar("Br. Désiré Niyonkuru", "/images/curia/desire.png",
                "Bursar of Custody", "other", 7,
                Arrays.asList(
                        "Born in Masango-Mutaho/ Burundi: 06.1985",
                        "Diocese: Archidiocese Gitega",
                        "Noviciate: 01.08.2009",
                        "Temporary profession: 1 August 2010",
                        "Solemn Profession: 11 June 2017",
                        "Diaconate Ordination: 12 August 2017",
                        "Priestly ordination: 2018"
                ));

        createFriar("Br. Désiré Ndikumana", "/images/curia/desirendi.png",
                "Bursar of Custody", "other", 8,
                Arrays.asList(
                        "Born in Burundi: 22.07.1990",
                        "Diocese: Gitega",
                        "Noviciate: 14.07.2017",
                        "Temporary profession: 15.07.2018",
                        "Solemn profession: 30.11.2024"
                ));

        createFriar("Br. Emmanuel Bizimana", "/images/curia/izimana.jpeg",
                "For Youfra Rwanda", "other", 9,
                Arrays.asList(
                        "Born in Rwanda: 25.12.1987",
                        "Diocese: Nyundo",
                        "Noviciate: 01.08.2015",
                        "Temporary profession: 15.072016",
                        "Solemn profession: 11.05.2023",
                        "Diaconate ordination: 12.05.2023",
                        "Priestly ordination: 02.12.2023"
                ));

        createFriar("Br. Fidele Nsengiyumva", "/images/curia/fidele.png",
                "Member from 2024", "other", 10,
                Arrays.asList(
                        "Born in Cyeza-Muhanga, Rwanda: 24.08.1962",
                        "Diocese: Kabgayi",
                        "Noviciate: 17.09.1992",
                        "Temporary profession: 13.06.1994",
                        "Solemn profession: 05.08.2000",
                        "Diaconate ordination: 07.06.2005",
                        "Priestly ordination: 14.05.2006"
                ));

        // Continue with remaining friars (11-36)
        seedRemainingDetailedFriars();

        // Friars without details (37-61)
        seedFriarsWithoutDetails();
    }

    private void seedRemainingDetailedFriars() {
        createFriar("Br. François d'Assizi Uwimana", "/images/curia/francoisda.png",
                "Member", "other", 11,
                Arrays.asList(
                        "Born in Nkanka- Cyangugu: 13 November 1994",
                        "Diocese: Cyangugu",
                        "Noviciate: 14.07.2016",
                        "Temporary profession: 15.07.2017",
                        "Solemn profession: 07.06.2024",
                        "Diaconate ordination: 08.06.2024",
                        "Priestly ordination: 26/06/2025"
                ));

        createFriar("Br. Georges Nintunze", "/images/curia/george.png",
                "Member", "other", 12,
                Arrays.asList(
                        "Born in Kirambi-Nyagihanga, Burundi: 23,07.1979",
                        "Diocese: Gitega",
                        "Noviciate: 23.07.2008",
                        "Temporary profession: 02.08.2009",
                        "Solemn profession: 05.06.2016",
                        "Diaconate ordination: 31.07.2016",
                        "Priestly ordination: 12.08.2017"
                ));

        createFriar("Br. Innocent Rutayisire", "/images/curia/innocent.png",
                "Coordinator OFS & Poor Clares Rwanda", "other", 13,
                Arrays.asList(
                        "Born in Mwendo-Ruhango, Rwanda: 05.05.1976",
                        "Diocese: Kagbayi",
                        "Noviciate: 15.08.2003",
                        "Temporary profession: 15.02.2005",
                        "Solemn profession: 16.06.2012",
                        "Diaconate ordination: 09.08.2012",
                        "Priestly ordination: 18.05.2013"
                ));

        createFriar("Br. Innocent Uwimana", "/images/curia/innocentuwi.png",
                "For Youfra", "other", 14,
                Arrays.asList(
                        "Born in Mbazi - Butare/Rwanda: 28.03.1983",
                        "Diocese: Butare",
                        "Noviciate: 14.07.2014",
                        "Temporary profession: 02.08.2015",
                        "Solemn profession: 19.05.2022",
                        "Diaconate ordination: 20.05.2022",
                        "Priestly ordination: 11.12.2022"
                ));

        // Friars 15-36 with detailed information
        String[][] friarsData = {
                {"Br. Jean Baptiste Ndagijimana", "/images/curia/jbanda.png", "15"},
                {"Br. Jean Capistran Musabyimana", "/images/curia/janvierizaba.png", "16"},
                {"Br. Jean Claude Bakundukize", "/images/curia/jean-claude.jpeg", "17"},
                {"Br. Jean Claude Ngendahimana", "/images/curia/jecengenda.png", "18"},
                {"Br. Jean Claude Nsengiyumva", "/images/curia/jeclanse.png", "19"},
                {"Br. Jean Damascene Karanganwa", "/images/curia/jean-dama.png", "20"},
                {"Br. Jean De Dieu Sebyenda", "/images/curia/jado.jpeg", "21"},
                {"Br. Jean Eric Mutabazi", "/images/curia/eric.png", "22"},
                {"Br. Joseph Bishyanuka", "/images/curia/josephbi.png", "23"},
                {"Br. Joseph Ntahompagaze", "/images/curia/josephnta.png", "24"},
                {"Br. Kizito Ngomanzungu", "/images/curia/kizito.jpeg", "25"},
                {"Br. Louis Marie Banderembako", "/images/curia/louis.png", "26"},
                {"Br. Marc Dusabimana", "/images/curia/marc.png", "27"},
                {"Br. Nicodeme Kibuzehose", "/images/curia/nicodemo.jpeg", "28"},
                {"Br. Noel Habimana", "/images/curia/noel.jpeg", "29"},
                {"Br. Philippe Nikiza", "/images/curia/philipe.jpeg", "30"},
                {"Br. Renatus Nshimirimana", "/images/curia/rena.png", "31"},
                {"Br. Serges Bigirimana", "/images/curia/serge.png", "32"},
                {"Br. Theonest Twahirwa", "/images/curia/2.jpg", "33"},
                {"Br. Thierry Nzoyikorera", "/images/curia/thierry.png", "34"},
                {"Br. Viateur Uwamungu", "/images/curia/noel.jpeg", "35"},
                {"Br. Victor Nkundayezu", "/images/curia/victor.jpeg", "36"}
        };

        for (String[] data : friarsData) {
            createFriar(data[0], data[1], "For Youfra", "other",
                    Integer.parseInt(data[2]), getDetailedInfo(data[0]));
        }
    }

    private List<String> getDetailedInfo(String name) {
        // Return appropriate details based on name
        // This is a simplified version - you can expand with actual data
        return Arrays.asList(
                "Born in Rwanda/Burundi",
                "Diocese: Various",
                "Formation details available"
        );
    }

    private void seedFriarsWithoutDetails() {
        String[][] friarsWithoutDetails = {
                {"Br. Bede Nirukiyimana", "/images/curia/bede.png", "37"},
                {"Br. Billy Crepin Mugisha", "/images/curia/billy.png", "38"},
                {"Br. Cedric Iradukunda", "/images/curia/cedric.png", "39"},
                {"Br. Cedric Nikuze", "/images/curia/ncedric.png", "40"},
                {"Br. Cedric Niyonkorera", "/images/curia/nicedric.png", "41"},
                {"Br. Charles Nduwayezu", "/images/curia/charles.png", "42"},
                {"Br. Ernest Niyongabo", "/images/curia/ernest.png", "43"},
                {"Br. Fabrice Emerusabe", "/images/curia/fabrice.png", "44"},
                {"Br. Felix Ndagijimana", "/images/curia/felix.png", "45"},
                {"Br. Flugence Uwera", "/images/curia/flugence.png", "46"},
                {"Br. Gaspard Nkundimana", "/images/curia/gaspard.png", "47"},
                {"Br. Herve Iruhiriye", "/images/curia/herve.png", "48"},
                {"Br. Jean Bosco Iraguha", "/images/curia/jbiragu.png", "49"},
                {"Br. Janvier Izabayo", "/images/curia/janvierizaba.png", "50"},
                {"Br. Japhet Mugenzarakiza", "/images/curia/japhet.png", "51"},
                {"Br. Jerome Bimenyimana", "/images/curia/jerome.png", "52"},
                {"Br. Miburo Dieudone", "/images/curia/miburo.png", "53"},
                {"Br. Olivier Dukunze", "/images/curia/oliver.png", "54"},
                {"Br. Serges Kanani", "/images/curia/sergess.png", "55"},
                {"Br. Shadrack Irankunda", "/images/curia/shadra.png", "56"},
                {"Br. Sylvain Hakizimana", "/images/curia/sylvai.png", "57"},
                {"Br. Theoneste Uwiringiyimana", "/images/curia/theo.png", "58"},
                {"Br. Theophile Habimana", "/images/curia/theophile.png", "59"},
                {"Br. Theophile Habiyaremye", "/images/curia/theophabi.png", "60"},
                {"Br. Thierry Mugaragu Nsengiyumva", "/images/curia/thierymuga.png", "61"}
        };

        for (String[] data : friarsWithoutDetails) {
            createFriar(data[0], data[1], "For Youfra", "other",
                    Integer.parseInt(data[2]), Collections.emptyList());
        }
    }

    private void seedNovices() {
        String[][] novices = {
                {"Novice Fiacre Ishimwe", "/images/curia/nfiacre.png", "1"},
                {"Novice Vedaste Banyurwaniki", "/images/curia/nveda.png", "2"},
                {"Novice Desire Mucyo", "/images/curia/ndesire.png", "3"},
                {"Novice Justin Irankunda", "/images/curia/njustin.png", "4"},
                {"Novice Joseph Manirakiza", "/images/curia/njoe.png", "5"},
                {"Novice Estein Ndayizeye", "/images/curia/nestein.png", "6"},
                {"Novice Olivier Irankunda", "/images/curia/noliver.png", "7"},
                {"Novice Erneste Irankunda", "/images/curia/nern.png", "8"}
        };

        for (String[] novice : novices) {
            createFriar(novice[0], novice[1], "Novice", "novice",
                    Integer.parseInt(novice[2]), Collections.emptyList());
        }
    }

    private void createFriar(String name, String image, String title,
                             String roleType, int order, List<String> details) {
        try {
            Friar friar = new Friar(name, image, title, roleType, order, details);
            friarRepository.save(friar);
        } catch (Exception e) {
            System.err.println("Error creating friar: " + name + " - " + e.getMessage());
            throw e;
        }
    }
}