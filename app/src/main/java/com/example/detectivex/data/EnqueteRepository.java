package com.example.detectivex.data;

import com.example.detectivex.R;
import com.example.detectivex.models.Difficulte;
import com.example.detectivex.models.Enquete;
import com.example.detectivex.models.Indice;
import com.example.detectivex.models.Suspect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
 * Règle d'écriture des enquêtes :
 * - le 1er suspect est le coupable (la liste est mélangée avant l'affichage)
 * - le 1er indice contredit le témoignage du coupable
 * - l'indice n° i innocente le suspect n° i (i de 2 à 8)
 * Ainsi chaque niveau (3, 5 ou 8) reste toujours résoluble.
 */
public class EnqueteRepository {

    private EnqueteRepository() { }

    public static List<Enquete> getToutes() {
        return Arrays.asList(diamant(), blackwood(), martin(), musee(), labo());
    }

    // Retourne l'enquête adaptée au niveau choisi
    public static Enquete getEnquete(int id, Difficulte difficulte) {
        for (Enquete e : getToutes()) {
            if (e.getId() == id) {
                List<Suspect> suspects = new ArrayList<>(
                        e.getSuspects().subList(0, difficulte.getNbSuspects()));
                List<Indice> indices = new ArrayList<>(
                        e.getIndices().subList(0, difficulte.getNbIndices()));
                Collections.shuffle(suspects);
                Collections.shuffle(indices);
                return new Enquete(e.getId(), e.getTitre(), e.getDescription(),
                        e.getImageRes(), e.getCoupable(), suspects, indices);
            }
        }
        throw new IllegalArgumentException("Enquête inconnue : " + id);
    }

    private static Suspect s(String nom, int age, String profession, String temoignage) {
        return new Suspect(nom, age, profession, temoignage);
    }

    private static Enquete creer(int id, String titre, String description, int image,
                                 Suspect[] suspects, String... textes) {
        List<Indice> indices = new ArrayList<>();
        for (String texte : textes) {
            indices.add(new Indice(texte));
        }
        return new Enquete(id, titre, description, image,
                suspects[0].getNom(), Arrays.asList(suspects), indices);
    }

    private static Enquete diamant() {
        return creer(1, "Le vol du diamant rouge",
                "Pendant une réception, le diamant rouge a disparu du coffre à 21h05 précises.",
                R.drawable.img_diamant,
                new Suspect[]{
                        s("Ahmed", 34, "Historien", "J'ai lu dans la bibliothèque de 20h45 à 21h30."),
                        s("Sami", 41, "Jardinier", "J'arrosais les rosiers. J'ai vu une ombre traverser le jardin."),
                        s("Salma", 29, "Pianiste", "J'ai joué au salon sans m'arrêter."),
                        s("Yassine", 23, "Serveur", "Je préparais les plateaux en cuisine."),
                        s("Lina", 31, "Journaliste", "J'étais au téléphone sur la terrasse."),
                        s("Omar", 45, "Agent de sécurité", "Je n'ai pas quitté la porte d'entrée."),
                        s("Nadia", 52, "Antiquaire", "J'ai quitté la réception en taxi avant 21h."),
                        s("Karim", 60, "Banquier", "Je jouais aux échecs avec notre hôte.")
                },
                "La bibliothèque était fermée à clé de 20h30 à 21h30 pour travaux.",
                "La caméra du jardin montre Sami près des rosiers de 21h00 à 21h10.",
                "Une vidéo d'invité montre Salma au piano de 21h00 à 21h12.",
                "Le chef confirme que Yassine est resté à ses côtés de 20h50 à 21h20.",
                "L'opérateur confirme un appel de Lina de 20h58 à 21h14, capté sur la terrasse.",
                "Le registre signé par les arrivants montre qu'Omar était à l'entrée à 21h05.",
                "Le reçu du taxi indique un départ de Nadia à 20h40.",
                "La feuille de partie, écrite par l'hôte, note un coup de Karim à 21h05.");
    }

    private static Enquete blackwood() {
        return creer(2, "Le meurtre du manoir Blackwood",
                "Lord Blackwood a été retrouvé sans vie dans son bureau. Le crime a eu lieu à 22h30, un soir d'orage.",
                R.drawable.img_blackwood,
                new Suspect[]{
                        s("Victor", 38, "Neveu du lord", "Je suis rentré à minuit. Avant, j'étais en ville."),
                        s("Eleanor", 55, "Gouvernante", "Je faisais la vaisselle avec la cuisinière."),
                        s("Henry", 47, "Médecin", "J'étais de garde à l'hôpital."),
                        s("Rose", 26, "Secrétaire", "J'étais dans le train de nuit."),
                        s("Arthur", 63, "Majordome", "Je réparais le générateur avec le voisin."),
                        s("Clara", 33, "Artiste", "Je parlais en direct à la radio locale."),
                        s("Edgar", 50, "Avocat", "Je dînais au restaurant du village."),
                        s("Margaret", 68, "Sœur du lord", "Je suis restée alitée, l'infirmière était là.")
                },
                "Le manteau de Victor, trempé, séchait dans le manoir dès 22h45.",
                "La cuisinière confirme qu'Eleanor est restée avec elle jusqu'à 23h.",
                "Le registre de l'hôpital montre qu'Henry opérait de 22h à 23h30.",
                "Le billet de Rose a été contrôlé à bord à 22h25, loin du manoir.",
                "Le voisin confirme qu'Arthur était avec lui de 22h15 à 22h50.",
                "L'enregistrement de la radio contient la voix de Clara en direct à 22h30.",
                "L'addition d'Edgar est réglée à 22h32 et le serveur le reconnaît.",
                "L'infirmière a pris la tension de Margaret à 22h30.");
    }

    private static Enquete martin() {
        return creer(3, "La disparition du professeur Martin",
                "Le professeur Martin a disparu de son bureau à l'université mardi à 18h.",
                R.drawable.img_martin,
                new Suspect[]{
                        s("Julien", 36, "Assistant", "Mardi, je n'ai pas pris ma voiture. J'étais chez moi."),
                        s("Sophie", 24, "Étudiante", "Je passais un examen oral."),
                        s("Marc", 49, "Doyen", "Je présidais une réunion du conseil."),
                        s("Inès", 30, "Chercheuse", "J'étais dans l'avion pour un colloque."),
                        s("Paul", 58, "Gardien", "J'étais chez le dentiste."),
                        s("Camille", 42, "Épouse du professeur", "Je donnais un cours de yoga."),
                        s("Hugo", 27, "Doctorant", "Je jouais un match de football."),
                        s("Léa", 35, "Bibliothécaire", "J'animais un atelier à la bibliothèque municipale.")
                },
                "La voiture de Julien est sortie du parking de l'université mardi à 18h10.",
                "Le procès-verbal d'examen montre que Sophie était interrogée à 18h.",
                "Cinq membres du conseil confirment la présence de Marc de 17h à 19h.",
                "La carte d'embarquement d'Inès a été scannée pour un vol parti à 17h30.",
                "Le dentiste confirme que Paul était sur le fauteuil de 17h45 à 18h30.",
                "Douze élèves confirment que Camille a enseigné de 17h30 à 18h45.",
                "La feuille de match montre un but de Hugo à 18h02.",
                "Les photos horodatées de l'atelier montrent Léa à 18h.");
    }

    private static Enquete musee() {
        return creer(4, "Le cambriolage du musée national",
                "Une statuette en or a été volée au musée national à 2h du matin.",
                R.drawable.img_musee,
                new Suspect[]{
                        s("Rachid", 44, "Gardien de nuit", "À 2h, je faisais ma ronde au deuxième étage."),
                        s("Amel", 37, "Conservatrice", "J'étais à l'étranger pour une exposition."),
                        s("Bilel", 28, "Électricien", "Je dépannais une boulangerie."),
                        s("Meriem", 32, "Restauratrice", "J'étais à la maternité avec ma sœur."),
                        s("Fares", 50, "Collectionneur", "Je participais à une vente aux enchères en ligne depuis mon hôtel."),
                        s("Hela", 26, "Guide", "J'étais à un mariage."),
                        s("Mehdi", 39, "Agent d'entretien", "Je travaillais dans un autre bâtiment."),
                        s("Sonia", 46, "Directrice", "J'étais en garde à vue pour un excès de vitesse.")
                },
                "Les capteurs n'ont détecté aucun passage au deuxième étage entre 1h et 3h.",
                "Le passeport d'Amel montre qu'elle n'est rentrée que le lendemain.",
                "Le boulanger confirme que Bilel a travaillé chez lui de 1h30 à 3h.",
                "La maternité a enregistré la présence de Meriem toute la nuit.",
                "La caméra de l'hôtel montre Fares dans le hall de 1h45 à 2h20.",
                "La vidéo du mariage montre Hela sur la piste à 2h.",
                "Le badge et la caméra placent Mehdi dans l'autre bâtiment à 2h.",
                "Le registre du commissariat confirme la présence de Sonia de 1h à 4h.");
    }

    private static Enquete labo() {
        return creer(5, "Le sabotage du laboratoire secret",
                "Les serveurs du laboratoire secret ont été sabotés à 23h15.",
                R.drawable.img_labo,
                new Suspect[]{
                        s("Nora", 34, "Ingénieure", "Mon badge est resté toute la soirée dans mon sac, chez moi."),
                        s("Adam", 29, "Informaticien", "Je jouais un tournoi en ligne depuis chez mes parents."),
                        s("Elias", 48, "Biologiste", "J'étais à une conférence du soir."),
                        s("Maya", 31, "Chimiste", "J'étais aux urgences."),
                        s("Victor", 55, "Chef de projet", "Je dînais avec des investisseurs."),
                        s("Yara", 27, "Stagiaire", "Je rentrais en bus."),
                        s("Samir", 43, "Vigile", "J'étais au poste de contrôle extérieur."),
                        s("Olga", 61, "Directrice scientifique", "J'étais en visioconférence depuis Tokyo.")
                },
                "Le badge de Nora a ouvert la salle des serveurs à 23h12.",
                "Les parents d'Adam et la diffusion du tournoi confirment sa présence à 23h15.",
                "La vidéo de la conférence montre Elias au micro à 23h15.",
                "La fiche des urgences indique que Maya était en examen à 23h.",
                "Trois investisseurs confirment que Victor est resté avec eux jusqu'à minuit.",
                "La caméra du bus montre Yara à bord de 23h00 à 23h30.",
                "La caméra extérieure montre Samir à son poste sans interruption.",
                "Le journal de la visioconférence montre Olga à l'écran, à Tokyo, à 23h15.");
    }
}