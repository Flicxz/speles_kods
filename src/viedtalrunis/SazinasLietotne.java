package viedtalrunis;

import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.JOptionPane;

public class SazinasLietotne extends Lietotne {
	
	private boolean videoZvani, sifresana;
	
	public SazinasLietotne(String nosaukums, String izstradatajs, double izmersMB, double cena, 
			String cels, boolean videoZvani, boolean sifresana) {
		super(nosaukums, izstradatajs, izmersMB, cena, cels);
		this.videoZvani = videoZvani;
		this.sifresana = sifresana;
	}
	
	public boolean irVideoZvani() {
		return videoZvani;
	}
	
	public boolean irSifresana() {
		return sifresana;
	}
	
	public void sutitZinu(String teksts) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
		File f = new File("skanas" + File.separator + "zinojums.wav");
		if(f.exists()) {
			AudioInputStream ais = AudioSystem.getAudioInputStream(f.getAbsoluteFile());
			Clip clip = AudioSystem.getClip();
			clip.open(ais);
			clip.start();
		}
		JOptionPane.showMessageDialog(null, "Ziņa nosūtīta: \"" + teksts + "\"",
				noteiktNosaukumu(), JOptionPane.INFORMATION_MESSAGE);
	}
	
	public void veiktVideoZvanu() {
		if(irVideoZvani()) {
			JOptionPane.showMessageDialog(null, "Savienojas videozvanam lietotnē " + noteiktNosaukumu() + "...",
					"Videozvans", JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(null, "Šī lietotne neatbalsta videozvanus!",
					"Kļūda", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public String izvadit() {
		return super.izvadit()
		+ "\nVideozvani: " + ((irVideoZvani()) ? "Ir" : "Nav")
		+ "\nZiņu šifrēšana: " + ((irSifresana()) ? "Ir" : "Nav") + "\n";
	}
}