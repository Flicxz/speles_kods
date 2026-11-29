package viedtalrunis;

import javax.swing.JOptionPane;

public class Spele extends Lietotne {
	
	private String zanrs;
	private boolean daudzspeletaju;
	private int limenis;
	
	public Spele(String nosaukums, String izstradatajs, double izmersMB, double cena, 
			String cels, String zanrs, boolean daudzspeletaju) {
		super(nosaukums, izstradatajs, izmersMB, cena, cels);
		this.zanrs = zanrs;
		this.daudzspeletaju = daudzspeletaju;
		this.limenis = 1;
	}
	
	public String noteiktZanru() {
		return zanrs;
	}
	
	public boolean irDaudzspeletaju() {
		return daudzspeletaju;
	}
	
	public int noteiktLimeni() {
		return limenis;
	}
	
	public void izietLimeni() {
		limenis++;
		JOptionPane.showMessageDialog(null, "Apsveicam! Sasniegts " + limenis + ". līmenis!",
				"Spēles progress", JOptionPane.INFORMATION_MESSAGE);
	}
	
	public String izvadit() {
		return super.izvadit()
		+ "\nSpēles žanrs: " + noteiktZanru()
		+ "\nDaudzspēlētāju režīms: " + ((irDaudzspeletaju()) ? "Ir" : "Nav")
		+ "\nPašreizējais līmenis: " + noteiktLimeni() + "\n";
	}
}