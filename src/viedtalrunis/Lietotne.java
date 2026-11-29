package viedtalrunis;

import java.awt.Image;
import java.net.URL;
import java.util.Random;

import javax.swing.ImageIcon;

public class Lietotne {
	
		private String nosaukums, izstradatajs;
		private double izmersMB, cena;
		private int reitings;
		ImageIcon bilde;
		Random rand = new Random();
		
		public Lietotne(String nosaukums, String izstradatajs, double izmersMB, double cena, String cels) {
			this.nosaukums = nosaukums;
			this.izstradatajs = izstradatajs;
			this.izmersMB = izmersMB;
			this.cena = cena;
			this.reitings = generetReitingu();
			this.bilde = ieliktBildi(cels);
		}
		
		public int generetReitingu() {
			return rand.nextInt(5) + 1; 
		}
		
		public ImageIcon ieliktBildi(String cels) {
			if(cels == null) return null;
			if(!cels.endsWith(".png"))
				cels += ".png";
			
			URL resurss = getClass().getResource(cels);
			if(resurss != null) {
				return new ImageIcon(new ImageIcon(resurss).getImage().
						getScaledInstance(100, 100, Image.SCALE_SMOOTH));
			}
			return null;
		}
		
		public ImageIcon apskatitBildi() {
			return bilde;
		}
		
		public String noteiktNosaukumu() {
			return nosaukums;
		}
		
		public String noteiktIzstradataju() {
			return izstradatajs;
		}
		
		public double noteiktIzmeru() {
			return izmersMB;
		}
		
		public double noteiktCenu() {
			return cena;
		}
		
		public int noteiktReitingu() {
			return reitings;
		}
		
		public void atjauninat(double papildusMB) {
			izmersMB += papildusMB;
		}
		
		public void mainitCenu(double jaunaCena) {
			if(jaunaCena >= 0) {
				cena = jaunaCena;
			}
		}
		
		public String izvadit() {
			return "Lietotnes nosaukums: " + noteiktNosaukumu()
			+ "\nIzstrādātājs: " + noteiktIzstradataju()
			+ "\nIzmērs: " + noteiktIzmeru() + " MB"
			+ "\nCena: " + noteiktCenu() + " EUR"
			+ "\nReitings: " + noteiktReitingu() + "/5 ★\n";
		}
	}