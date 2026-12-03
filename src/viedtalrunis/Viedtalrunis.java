package viedtalrunis;

import java.io.IOException;
import java.util.Arrays;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.JOptionPane;

public class Viedtalrunis {

	public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
		String izvelne;
		int izvelesIndekss;
		String[] darbibas = {"Instalēt lietotni", "Lietotņu saraksts", "Izsaukt metodi", "Izslēgt telefonu"};
		String[] veidi = {"Parasta lietotne", "Spēle", "Saziņas lietotne"};
		String[] atbilde = {"Jā", "Nē"};
		
		Object[] lietotnes = new Object[100];
		int lietIndekss = 0;
		
		do {
			izvelne = (String) JOptionPane.showInputDialog(null, 
					"Izvēlies darbību", "Viedtālrunis", JOptionPane.QUESTION_MESSAGE,
					null, darbibas, darbibas[0]);
			
			if(izvelne == null) break;
			izvelesIndekss = Arrays.asList(darbibas).indexOf(izvelne);
			
			switch(izvelesIndekss) {
			case 0: 
				izvelne = (String) JOptionPane.showInputDialog(null, 
						"Izvēlies lietotnes veidu", "Izvēle", JOptionPane.QUESTION_MESSAGE,
						null, veidi, veidi[0]);
				if(izvelne == null) break;
				
				int veidaIndekss = Arrays.asList(veidi).indexOf(izvelne);
				
				String nosaukums = JOptionPane.showInputDialog("Norādi lietotnes nosaukumu:");
				if(nosaukums == null) break;
				
				String izstradatajs = JOptionPane.showInputDialog("Norādi izstrādātāju:");
				if(izstradatajs == null) break;
				
				double izmers = Double.parseDouble(JOptionPane.showInputDialog("Norādi izmēru (MB):"));
				double cena = Double.parseDouble(JOptionPane.showInputDialog("Norādi cenu (EUR):"));
				
				String cels, mape;
				
				if(veidaIndekss == 0) { 
					mape = "imgLietotnes";
					cels = Metodes.izveletiesBildi(mape);
					
					lietotnes[lietIndekss] = new Lietotne(nosaukums, izstradatajs, izmers, cena, cels);
					lietIndekss++;
					JOptionPane.showMessageDialog(null, "Instalēta parastā lietotne!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
					
				} else if(veidaIndekss == 1) { 
					mape = "imgSpeles";
					cels = Metodes.izveletiesBildi(mape);
					
					
					lietotnes[lietIndekss] = new Spele(nosaukums, izstradatajs, izmers, cena, cels);
					lietIndekss++;
					JOptionPane.showMessageDialog(null, "Instalēta spēle!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
					
				} else if(veidaIndekss == 2) {
					mape = "imgSazina";
					cels = Metodes.izveletiesBildi(mape);
					
					izvelne = (String) JOptionPane.showInputDialog(null, "Vai ir videozvani?", 
							"Jautājums", JOptionPane.QUESTION_MESSAGE, null, atbilde, atbilde[0]);
					boolean video = (Arrays.asList(atbilde).indexOf(izvelne) == 0);
					
					izvelne = (String) JOptionPane.showInputDialog(null, "Vai ir ziņu šifrēšana?", 
							"Jautājums", JOptionPane.QUESTION_MESSAGE, null, atbilde, atbilde[0]);
					boolean sifr = (Arrays.asList(atbilde).indexOf(izvelne) == 0);
					
					lietotnes[lietIndekss] = new SazinasLietotne(nosaukums, izstradatajs, izmers, cena, cels, video, sifr);
					lietIndekss++;
					JOptionPane.showMessageDialog(null, "Instalēta saziņas lietotne!", "Paziņojums", JOptionPane.INFORMATION_MESSAGE);
				}
				break;
				
			case 1: 
				if(lietIndekss == 0) {
					JOptionPane.showMessageDialog(null, "Nav instalēta neviena lietotne!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
				} else {
					for(int i = 0; i < lietIndekss; i++) {
						Lietotne l = (Lietotne) lietotnes[i];
						JOptionPane.showMessageDialog(null, l.izvadit(), "Lietotnes info", 
								JOptionPane.INFORMATION_MESSAGE, l.apskatitBildi());
					}
				}
				break;
				
			case 2: 
				if(lietIndekss == 0) {
					JOptionPane.showMessageDialog(null, "Nav instalēta neviena lietotne!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
					break;
				}
				
				String[] nosaukumuSaraksts = new String[lietIndekss];
				for(int i = 0; i < lietIndekss; i++) {
					nosaukumuSaraksts[i] = ((Lietotne) lietotnes[i]).noteiktNosaukumu();
				}
				
				String izveletaLiet = (String) JOptionPane.showInputDialog(null, 
						"Izvēlies lietotni:", "Darbība ar lietotni", JOptionPane.QUESTION_MESSAGE,
						null, nosaukumuSaraksts, nosaukumuSaraksts[0]);
				if(izveletaLiet == null) break;
				
				int idx = Arrays.asList(nosaukumuSaraksts).indexOf(izveletaLiet);
				
				if (lietotnes[idx] instanceof SazinasLietotne) {
					String[] opcijas = {"Sūtīt ziņu", "Veikt videozvanu"};
					String opcija = (String) JOptionPane.showInputDialog(null, "Izvēlies darbību:",
							"Saziņa", JOptionPane.QUESTION_MESSAGE, null, opcijas, opcijas[0]);
					if (opcija != null) {
						if ("Sūtīt ziņu".equals(opcija)) {
							String zina = JOptionPane.showInputDialog("Ievadi ziņas tekstu:");
							if (zina != null) ((SazinasLietotne) lietotnes[idx]).sutitZinu(zina);
						} else if ("Veikt videozvanu".equals(opcija)) {
							((SazinasLietotne) lietotnes[idx]).veiktVideoZvanu();
						}
					}
				} else if (lietotnes[idx] instanceof Spele) {
					String[] opcijas = {"Spēlēt spēli", "Atjaunināt"};
					String opcija = (String) JOptionPane.showInputDialog(null, "Izvēlies darbību:",
							"Spēle", JOptionPane.QUESTION_MESSAGE, null, opcijas, opcijas[0]);
					if (opcija != null) {
						if ("Spēlēt spēli".equals(opcija)) {
							((Spele) lietotnes[idx]).palaist();
						} else if ("Atjaunināt".equals(opcija)) {
							double mb = Double.parseDouble(JOptionPane.showInputDialog("Cik MB pievienot atjauninājumam?"));
							((Lietotne) lietotnes[idx]).atjauninat(mb);
							JOptionPane.showMessageDialog(null, "Lietotne atjaunināta!");
						}
					}
				} else {
					double mb = Double.parseDouble(JOptionPane.showInputDialog("Cik MB pievienot atjauninājumam?"));
					((Lietotne) lietotnes[idx]).atjauninat(mb);
					JOptionPane.showMessageDialog(null, "Lietotne atjaunināta!");
				}
				break;
			}
			
		} while(izvelesIndekss != 3);
	}
}