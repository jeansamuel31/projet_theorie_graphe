package projet;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class LC9_main {
	
	//On crée un scanner global pour tout le programme
		public static final Scanner CLAVIER = new Scanner(System.in); 
		 
		public static HashMap<Sommet, HashMap<Sommet, Integer>> pi;
		
		public static FileWriter file;
		public static PrintWriter outputFile;
		 
	//Classe pour recupérer un sommet
	/**************************************************/
	
	public static class Sommet {

		// la valeur du sommet	
		private int valeur; 

		public Sommet(int valeur) {
			this.valeur = valeur;
		}

		/**
		 * @return the valeur
		 */
		public int getValeur() {
			return valeur;
		}

		/**
		 * @param valeur the valeur to set
		 */
		public void setValeur(int valeur) {
			this.valeur = valeur;
		}
		
		@Override
		public String toString() {
			return valeur + " ";
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + valeur;
			return result;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj) {
				return true;
			}
			if (!(obj instanceof Sommet)) {
				return false;
			}
			Sommet other = (Sommet) obj;
			if (valeur != other.valeur) {
				return false;
			}
			return true;
		}
		
	}
	
	/***************************************************/
	
	//Classe pour récupérer un arc du graphe
	public static class Arc {

		private int poids;
		private Sommet debut;
		private Sommet fin;
		
		
		public Arc(int val, Sommet init, Sommet fin) {
			this.setDebut(init);
			this.setFin(fin);
			this.setPoids(val);
		}


		/**
		 * @return the poids
		 */
		public int getPoids() {
			return poids;
		}


		/**
		 * @param poids the poids to set
		 */
		public void setPoids(int poids) {
			this.poids = poids;
		}


		/**
		 * @return the debut
		 */
		public Sommet getDebut() {
			return debut;
		}


		/**
		 * @param debut the debut to set
		 */
		public void setDebut(Sommet debut) {
			this.debut = debut;
		}


		/**
		 * @return the fin
		 */
		public Sommet getFin() {
			return fin;
		}


		/**
		 * @param fin the fin to set
		 */
		public void setFin(Sommet fin) {
			this.fin = fin;
		}
		
		@Override
		public String toString() {
			if(poids != Graphe.VIDE)
				return debut + " -> " + fin + " = " + poids;
			else
				return debut + " -> " + fin + " = ";
		}


		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ((debut == null) ? 0 : debut.hashCode());
			result = prime * result + ((fin == null) ? 0 : fin.hashCode());
			result = prime * result + poids;
			return result;
		}


		@Override
		public boolean equals(Object obj) {
			if (this == obj) {
				return true;
			}
			if (!(obj instanceof Arc)) {
				return false;
			}
			Arc other = (Arc) obj;
			if (debut == null) {
				if (other.debut != null) {
					return false;
				}
			} else if (!debut.equals(other.debut)) {
				return false;
			}
			if (fin == null) {
				if (other.fin != null) {
					return false;
				}
			} else if (!fin.equals(other.fin)) {
				return false;
			}
			if (poids != other.poids) {
				return false;
			}
			return true;
		}
		
		
	}
	
	/*******************************************************/
	
	//Classe pour récupérer un graphe
	public static class Graphe {
		//Nbre de sommets du graphe
		private int nbreSommets;
		
		//Le nombre d'arcs du graphe
		private int nbreArcs; 
		
		//La liste des arcs du graphe
		private LinkedList<Arc> listeArcs; 
		
		public static final int VIDE = 42;
		
		public Graphe(int nbreSommets, int nbreArcs) {
			this.setNbreSommets(nbreSommets);
			this.setNbreArcs(nbreArcs);
			this.setListeArcs(new LinkedList<Arc>());
		}

		//Constructeur de copie
		public Graphe(Graphe graphe) {
			this.nbreSommets = graphe.nbreSommets;
			this.nbreArcs = graphe.nbreArcs;
			this.listeArcs = new LinkedList<Arc>();
			for(Arc a : graphe.listeArcs) {
				this.listeArcs.add(a);
			}
		}
		
		/**
		 * @return the nbreSommets
		 */
		public int getNbreSommets() {
			return nbreSommets;
		}

		/**
		 * @param nbreSommets the nbreSommets to set
		 */
		public void setNbreSommets(int nbreSommets) {
			this.nbreSommets = nbreSommets;
		}

		/**
		 * @return the nbreArcs
		 */
		public int getNbreArcs() {
			return nbreArcs;
		}

		/**
		 * @param nbreArcs the nbreArcs to set
		 */
		public void setNbreArcs(int nbreArcs) {
			this.nbreArcs = nbreArcs;
		}

		/**
		 * @return the listeArcs
		 */
		public LinkedList<Arc> getListeArcs() {
			return listeArcs;
		}

		/**
		 * @param listeArcs the listeArcs to set
		 */
		public void setListeArcs(LinkedList<Arc> listeArcs) {
			this.listeArcs = listeArcs;
		}

		/**
		 * @param e
		 * @return
		 * @see java.util.LinkedList#add(java.lang.Object)
		 */
		public boolean add(Arc e) {
			return listeArcs.add(e);
		}
			
		@Override
		public String toString() {
			
			StringBuilder stringBuilder = new StringBuilder();
			stringBuilder.append(nbreSommets + "\n");
			if(this.getListeArcs().isEmpty())
				stringBuilder.append(nbreArcs + "\n");
			else
				stringBuilder.append(this.getListeArcs().size() + "\n");
			
			for(Arc a : listeArcs) {
				stringBuilder.append(a);
				stringBuilder.append("\n");
			}
			
			return stringBuilder.toString();
		}
		
		
		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ((listeArcs == null) ? 0 : listeArcs.hashCode());
			result = prime * result + nbreArcs;
			result = prime * result + nbreSommets;
			return result;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj) {
				return true;
			}
			if (!(obj instanceof Graphe)) {
				return false;
			}
			Graphe other = (Graphe) obj;
			if (listeArcs == null) {
				if (other.listeArcs != null) {
					return false;
				}
			} else if (!listeArcs.equals(other.listeArcs)) {
				return false;
			}
			if (nbreArcs != other.nbreArcs) {
				return false;
			}
			if (nbreSommets != other.nbreSommets) {
				return false;
			}
			return true;
		}

		/*
		 * Fonction qui permet d'avoir la liste de tous les sommets du graphe
		 * */
		public LinkedList<Sommet> listeDesSommets() {
			//On cree une liste pour récupérer tous les sommets du graphe
			LinkedList<Sommet> sommets = new LinkedList<Sommet>();
			
			//On parcourt la liste des arcs du graphe pour en ressortir les sommets
			for(Arc a : this.getListeArcs()) {
				
				//On vérifie que le sommet initial de l'arc n'est pas déjà dans la liste
				if(!sommets.contains(a.getDebut()))
					sommets.add(a.getDebut());
				
				//On vérifie que le sommet final de l'arc n'est pas déjà dans la liste
				if(!sommets.contains(a.getFin()))
				sommets.add(a.getFin());
			}
			
			return sommets;
		}
		
		
		//Fonction qui récupère un arc en fonction de ses sommets dans le graphe
		public Arc getArc(Sommet init, Sommet fin) {
			//Ces deux lignes permettent de s'assurer que les arguments passés en paramètre ne sont pas nuls
			Objects.requireNonNull(init);
			Objects.requireNonNull(fin);
			
			//On parcourt tous nos arcs
			for(Arc a : this.listeArcs) {
				
				//On renvoie celui pour lequel la condition est verifiee
				if(a.getDebut().equals(init) && a.getFin().equals(fin)) 
					return a;
			}
			
			return null;
		}
		
		//Matrice d'adjacence
		
		public HashMap<Sommet, HashMap<Sommet, Integer>> matriceAdjacence(){
			
			//On déclare la matrice 
			HashMap<Sommet, HashMap<Sommet, Integer>> matriceAdj = 
					new HashMap<Sommet, HashMap<Sommet, Integer>>();
			
			
			for(Sommet sommet1 : this.listeDesSommets())  {
				
				HashMap<Sommet, Integer> ligne = new HashMap<Sommet, Integer>();
				
				for(Sommet sommet2 : this.listeDesSommets()) {
					
					Arc a = this.getArc(sommet1, sommet2);
		
					if (a != null)
						ligne.put(sommet2, a.getPoids());
					else
						ligne.put(sommet2, VIDE);
					
					matriceAdj.put(sommet1, ligne);
				}
				
			}
			
			return matriceAdj;
		}
		
		

		
		//Afficher la matrice 
		public static void afficherMatrice(HashMap<Sommet, HashMap<Sommet, Integer>> matriceValeurs, PrintWriter outputFile) { 
			
			   //On saute une ligne
		       System.out.println(); 
		       outputFile.println();
		       
		       //On cree une boucle pour parcourir les lignes
		       for (int j = 0; j < matriceValeurs.size(); j++) {
		    	   
		    	 //On affiche la premiere ligne du tableau, mais aussi les premiers caract�res de chaque ligne
		          
		    	   if (j == 0) { 
		               System.out.print("");
		               outputFile.print("");
		              
		               
		               Sommet s = new Sommet(j);
		    	       
		               //On parcourt le tableau dans les colonnes
		    	       for (int i = 0; i < matriceValeurs.get(s).size(); i++) {
		    	    	   
		    	    	   //On affiche les différentes colonnes de la premiere ligne
		    	           System.out.print(String.format("%" + 8 + "s", i));
		    	           outputFile.print(String.format("%" + 8 + "s", i));
		    	           
		    	       }
		           }
		           
		           //On affiche les numeros des colonnes
		           System.out.print("\n\n" + String.format("%-" + 7 + "s", j));
		           outputFile.print("\n\n" + String.format("%-" + 7 + "s", j));
		           
		         Sommet s1 = new Sommet(j);
		         
		         //On cree une deuxieme boucle pour parcourir les colonnes
			     for(int i = 0; i < matriceValeurs.get(s1).size(); i++) { 
			           
			    	 Sommet s2 = new Sommet(i);
			    	 
			    	 if(matriceValeurs.get(s1).get(s2) != Graphe.VIDE) {
			        	//Nous permet d'afficher les nombres
			            System.out.print(String.format("%-" + 8 + "s", (matriceValeurs.get(s1).get(s2))));
			         	outputFile.print(String.format("%-" + 8 + "s", (matriceValeurs.get(s1).get(s2))));
			         }
			    	 else {
			        	   //Nous permet d'afficher le signe -
			               System.out.print(String.format("%-" + 8 + "s", "*"));
			               outputFile.print(String.format("%-" + 8 + "s", "*"));
			              
			         }     
			            
			       }
			   }
		       
		       //Retours a la ligne
			   System.out.println("\n\n");
			   outputFile.println("\n\n");
			  
			}
		
		//Algo de Floyd
		
		public void algoFloyd(HashMap<Sommet, HashMap<Sommet, Integer>> matriceD, LinkedList<Sommet> listeDesSommets) {
			
			 pi = new HashMap<Sommet, HashMap<Sommet, Integer>>();
			
			//Initialisation du pi
			for(Sommet debut : listeDesSommets) {
				pi.put(debut, new HashMap<Sommet, Integer>());
				
				for(Sommet fin : listeDesSommets) {
					if(matriceD.get(debut).get(fin) != Graphe.VIDE)
						pi.get(debut).put(fin, debut.getValeur());
					else
						pi.get(debut).put(fin, Graphe.VIDE);
				}
			}
			
			
			for(Sommet inter : listeDesSommets) {
				
				for(Sommet debut : listeDesSommets) {
				
					for(Sommet fin : listeDesSommets) {
						
						if(!( (matriceD.get(debut).get(inter) == Graphe.VIDE  ||
								matriceD.get(inter).get(fin) == Graphe.VIDE)
								|| (matriceD.get(debut).get(fin) != Graphe.VIDE && 
								matriceD.get(debut).get(fin) < matriceD.get(debut).get(inter) + 
								                               matriceD.get(inter).get(fin)) )) {
							matriceD.get(debut).put(fin, matriceD.get(debut).get(inter) + matriceD.get(inter).get(fin));
							pi.get(debut).put(fin, inter.getValeur());
							
						}
					}
				}
				
			}
		}
		
		
		//CIRCUIT ABSORBANT ???
		
		public boolean circuitAbsorbant(HashMap<Sommet, HashMap<Sommet, Integer>> matriceD2, LinkedList<Sommet> listeDesSommets) {
			//créer une nouvelle matrice copie de matriceD
			HashMap<Sommet, HashMap<Sommet, Integer>> matriceD = new HashMap<Sommet, HashMap<Sommet, Integer>>();
			
			for(Sommet debut : listeDesSommets) {
				matriceD.put(debut, new HashMap<Sommet, Integer>());
				
				for(Sommet fin : listeDesSommets) {
					matriceD.get(debut).put(fin ,matriceD2.get(debut).get(fin));
				}
			}
			
			//On refait l'algo de Floyd sur la nouvelle matrice D 
			for(Sommet inter : listeDesSommets) {
							
				for(Sommet debut : listeDesSommets) {
				
					for(Sommet fin : listeDesSommets) {
						
						if(!( (matriceD.get(debut).get(inter) == Graphe.VIDE  ||
								matriceD.get(inter).get(fin) == Graphe.VIDE)
								|| (matriceD.get(debut).get(fin) != Graphe.VIDE && 
								matriceD.get(debut).get(fin) < matriceD.get(debut).get(inter) + 
								                               matriceD.get(inter).get(fin)) )) {
							matriceD.get(debut).put(fin, matriceD.get(debut).get(inter) + matriceD.get(inter).get(fin));
							
						}
					}
				}
				
			}
			
			for(Sommet debut : listeDesSommets) {
				
				for(Sommet fin : listeDesSommets) {
					if(matriceD.get(debut).get(fin)  != matriceD2.get(debut).get(fin))
						return true;
				}
			}
			
			return false;
			
		}
		
		//Chemin le plus court entre deux chemins
		public ArrayList<Integer> chemin(int a, int b){
			Sommet debut = new Sommet(a);
			Sommet fin = new Sommet(b);
			Sommet inter;
			
			ArrayList<Integer> chemin = new ArrayList<Integer>();
			inter = new Sommet(pi.get(debut).get(fin));
			chemin.add(fin.getValeur());
			chemin.add(inter.getValeur());
			
			if(inter.getValeur() == Graphe.VIDE) {
				System.out.println("Pas de chemin entre ces deux points");
				return null;
			}
			
			while(debut.getValeur() != inter.getValeur()) {
				inter = new Sommet(pi.get(debut).get(inter));
				chemin.add(inter.getValeur());
			}
			Collections.reverse(chemin);
			
			return chemin;
			
		}
		
		
	}

	
	
	/****************************************************/
	
	public static HashMap<Integer, Graphe> lectureGraphe() throws IOException{
	   
	   //Chemin du vers tous les graphes	
	   String cheminFichier = "src/LC9-GraphesTest/LC9-graphe"; 
	       
       System.out.println("Choisissez le numéro du graphe à tester ? : "); 
       
       //On recupere le numero du graphe
       int numeroGraphe;
       
       //On fait le try catch pour controler la saisie de l'utilisateur
       try {
    	   numeroGraphe = CLAVIER.nextInt();
    	   CLAVIER.nextLine();
       } catch(Exception e) {
    	   System.err.println("Erreur de saisie");
    	   CLAVIER.nextLine();
    	   return null;
       }
       
       //On complete le nom du fichier avec le numero
       cheminFichier += numeroGraphe + ".txt"; 
       
       //On affiche
       System.out.println("Nom du fichier : " + cheminFichier);        
       
       File file = new File(cheminFichier);;
       FileReader fileReader;
       BufferedReader bufferedReader;
       
	   try {  
		   
	       fileReader = new FileReader(file);
		   bufferedReader = new BufferedReader(fileReader);
		
		   bufferedReader.toString();
		   
		   // Correspond a une ligne du fichier
		   String line;
		   
		   int k = 0;
		   int nbreSommets = 0, nbreArcs = 0;
		   
		   Sommet debut = null;
		   Sommet fin = null;
		   int valeur = Graphe.VIDE;
				   
		   Graphe graphe = null;
		   
		   while((line = bufferedReader.readLine()) != null) {
			   //Pour récupérer les deux premières lignes, le nombre de sommets et d'arcs
			   if(k < 2) {
				   
				   if(k == 0) {
					   try {
						   nbreSommets = Integer.parseInt(line.trim());
					   } catch(Exception e) {
						   System.out.println("Erreur de lecture du fichier !");
						   fileReader.close();
						   bufferedReader.close();
						   return null;
					   }
				   }
				   
				   if(k == 1) {
					   try {
						   nbreArcs = Integer.parseInt(line.trim());
						   
						   graphe = new Graphe(nbreSommets, nbreArcs);
					   } catch(Exception e) {
						   System.out.println(e.getMessage());
						   System.out.println("Erreur de lecture du fichier !");
						   fileReader.close();
						   bufferedReader.close();
						   return null;
					   }
				   }
					   
			   }
				   
			   else
			   {
				   
				   	  // On déclare une variable arc qui représente la ligne sommet1 sommet2 valeur de l'arc
				      //Ce sera une liste de chaine de caractères
					  LinkedList<StringBuilder> arc = new LinkedList<StringBuilder>();
					  debut = null;
					  fin = null;
					  valeur = Graphe.VIDE;
					  
					  //On lui ajoute alors une première chaine 
					  arc.add(new StringBuilder());
					  
					  //La variable j est utilisée pour parcourir les petites chaines de la liste arc
					  //C'est a dire les indices des string sommet1, sommet2, valeur
					  int j = 0;
				
					  for(int i = 0; i < line.length(); i++) {
						   if(line.charAt(i) != ' ')
							   arc.get(j).append(line.charAt(i));
						   else
						   {
							   arc.add(new StringBuilder());
							   j++;   
						   }
					   }
					  
					try {
						debut = new Sommet(Integer.parseInt(arc.get(0).toString()));
					} catch(Exception e) {
						System.out.println(e.getMessage());
					}
					
					try {
						fin = new Sommet(Integer.parseInt(arc.get(1).toString()));
					} catch(Exception e) {
						System.out.println(e.getMessage());
					}
					
					
					try {
						valeur = Integer.parseInt(arc.get(2).toString());
					} catch(Exception e) {
						System.out.println(e.getMessage());
					}
					
					//System.out.println(sommetInit.getNumeroSommet() + "  "+ sommetFinal.getNumeroSommet()+ "  "+ valeur);
					
					if(fin == null && debut == null && valeur == Graphe.VIDE) {
						//System.out.println("Ligne vide dans la lecture du fichier");
					}
					else {
						Arc a = new Arc(valeur, debut, fin);
						graphe.add(a);
					}	
			   }
			   
			   k++;
			   
		   }

		   fileReader.close();
		   bufferedReader.close();
		 
		   
		   //On a fait ça pour pouvoir retourner le graphe et son numero
		   //Ce sera utile pour la sauvegarde de la Trace du graphe
		   HashMap<Integer, Graphe> grapheNumeroGraphe = new HashMap<Integer, Graphe>();
		   grapheNumeroGraphe.put(numeroGraphe, graphe);
		   
		   return grapheNumeroGraphe;  
		   
	   } catch(FileNotFoundException e) {
		   // Afficher dans le cas ou le fichier n'existe pas
		   System.err.println("Le fichier " + cheminFichier + " n'a pas de ete trouvé !!");
		   
	   }catch(IOException e) {
		   System.err.println("Impossible de lire le contenu du fichier" + file.toString());
		   
       }
	return null;

	       
	}
	
	 
	public static void main(String[] args) throws IOException {
		lancerAlgo();	    
	}
	    	    
	
    public static void lancerAlgo() {
    	
			
	   //On déclare un objet de type Graphe qui représente le graphe
	   Graphe g = null;
       
       //Condition pour continuer le programme en boucle
       boolean continuer = true;
       
       //Pour recupérer le choix de l'utilisateur par la suite
       String choix;
       
       //On crée un fichier pour sauvegarder nos résultats
       int numeroFichier = 0;
       HashMap<Integer, Graphe> numeroGraphe = null;
     
       
       //Boucle pour reboucler l'algo
       while (continuer)
    	  
		try {
			
			//On lit le graphe et son numéro
			numeroGraphe = lectureGraphe();
			
			//Si l'ouverture renvoie le null alors il y a eu un probl�me et donc on reprend la fonction
			if(numeroGraphe == null) {
				System.out.println("Erreur de saisie !! Veuillez réessayer.");
				lancerAlgo();
			}
				
			
			//Petite boucle pour recuperer le graphe et son numero
			for(int i = 1; i > 0; i++)
				if(numeroGraphe.containsKey(i)) {
					g = numeroGraphe.get(i);
					numeroFichier = i;
					break;
				}
					
			
			//On peut maintenant ouvrir le fichier où les traces seront sauvegardées
			//Le false permet d'écraser les anciennes données qu'il y avait déjà dans le fichier
			file = new FileWriter("src/LC9-TracesExecution/LC9-trace" + numeroFichier + ".txt", false);
			
			//On ouvre maintenant le fichier avec PrintWriter pour pouvoir �crire ce qu'on veut
			outputFile = new PrintWriter(file);
			
			//On affiche le graphe
			System.out.println(g.toString());
			
			//On affiche ensuite si le graphe est valide : 
			/*System.out.println(g.verifierValidite());
			
			//Si le graphe n'est pas valide
			//On ne travaille pas avec et on relance le programme
			if(!g.verifierValidite()) {
				System.out.println("Le graphe ne respecte pas les critères");
				lancerAlgo();
			}*/
			
			
			 //Affichage du graphe
			 outputFile.println("*DEUXIEME ETAPE : AFFICHAGE DU GRAPHE");
			
			 //On affiche la matrice 
			 System.out.println("Affichage du graphe");
			 HashMap<Sommet, HashMap<Sommet, Integer>> matriceValeurs = g.matriceAdjacence();
			 Graphe.afficherMatrice(matriceValeurs, outputFile);
	         
	        
			 //Algo de Floyd		   
			 System.out.println("Algorithme de Floyd");
			 outputFile.println("Algorithme de Floyd");
			 
			 g.algoFloyd(matriceValeurs, g.listeDesSommets());
			 System.out.println("Matrice D");
			 outputFile.println("Matrice D");
			 
			 Graphe.afficherMatrice(matriceValeurs, outputFile);
			 
			 System.out.println("Matrice Pi");
			 outputFile.println("Matrice Pi");
			 
			 Graphe.afficherMatrice(pi, outputFile);
			 
			 System.out.println("Y a t-il un circuit absorbant ? ");
			 outputFile.println("Y a t-il un circuit absorbant ? ");
			 boolean siCircuitAbsorbant = g.circuitAbsorbant(matriceValeurs, g.listeDesSommets());
			 
			 System.out.println(siCircuitAbsorbant);
			 outputFile.println(siCircuitAbsorbant);

			    
	         
			 if(!siCircuitAbsorbant) {
				 System.out.println("Chemin le plus court entre deux sommets");
				 System.out.println("Sommet 1 : ");
				 int sommet1 = CLAVIER.nextInt(); 
	             CLAVIER.nextLine();
	             
	             System.out.println("Sommet 2  : ");
	             int sommet2 = CLAVIER.nextInt(); 
	             CLAVIER.nextLine();
	             
	             System.out.println("Le plus court chemin entre " + sommet1 + " et " + sommet2 + " est : " 
	                                + g.chemin(sommet1, sommet2)) ;
				   
					
			 }
			else {
				System.out.println("Il y a un circuit absorbant !!");
			}
			 outputFile.close();
			 
			 do {
	        	   //Demande  l'utilisateur s'il veut recommencer
	               System.out.print("Voulez vous tester un nouveau graphe ? Taper oui ou non "); 
	               
	               //On recupere son choix
	               choix = CLAVIER.next(); 
	               CLAVIER.nextLine();
	               if (choix.equals("non"))
	                   continuer = false;
	           } while (!choix.equals("non") && !choix.equals("oui"));      
	         
		} catch (IOException e1) {
			e1.printStackTrace();
		} 
		
}
		
}

