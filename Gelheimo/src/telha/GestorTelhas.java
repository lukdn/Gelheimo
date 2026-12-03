package telha;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import main.PainelJogo;
import main.utilidadesferramentas;

public class GestorTelhas {
	
	PainelJogo pj;
	public Telha[] telha;
	public int mapatelha[][];
	
	public GestorTelhas(PainelJogo pj) {
		
		this.pj = pj;
		
		telha = new Telha[50];
		mapatelha = new int [pj.maxmundocoluna][pj.maxmundohorizontal];
		
		getTileimage();
		CarregarMapa("/mapas/MapaMundo.txt");

		
	}
	
	public void getTileimage() {
			
			setup(0, "terra_1", false);
			setup(1, "terra_2", false);
			setup(2, "pedra_neve_1", true);
			setup(3, "pedra_neve_2", true);
			setup(4, "ceu", true);
			setup(5, "nuvem_1", true);
			setup(6, "nuvem_2", true);
			setup(7, "pedra_1", true);
			setup(8, "pedra_2", true);
			setup(9, "pedra2_1", true);
			setup(10, "pedra2_2", true);
			setup(11, "pedra2_neve_1", true);
			setup(12, "pedra2_neve_2", true);
			setup(13, "neve_1", false);
			setup(14, "neve_2", false);
			setup(15, "arvore_1", true);
			setup(16, "arvore_2", true);
			setup(17, "arvore_neve_1", true);
			setup(18, "arvore_neve_2", true);
			setup(19, "montanha_1", true);
			setup(20, "montanha_2", true);
			setup(21, "montanha_3", true);
			setup(22, "montanha_neve_1", true);
			setup(23, "montanha_neve_2", true);
			setup(24, "montanha_terra_1", true);
			setup(25, "montanha_terra_2", true);
			setup(26, "montanha_neve_3", true);
			setup(27, "montanha_neve_4", true);
			setup(28, "montanha_neve_5", true);
			setup(29, "montanha_terra_3", true);
			setup(30, "montanha_terra_4", true);
			setup(31, "montanha_terra_5", true);
	}
	
	
	public void setup(int index, String caminhodaImagem, boolean colisao) {
		
		utilidadesferramentas uferra = new utilidadesferramentas();
		
		try{
			telha[index] = new Telha();
			telha[index].imagem = ImageIO.read(getClass().getResourceAsStream("/telhas/" + caminhodaImagem +".png"));
			telha[index].imagem = uferra.Escalarimagem(telha[index].imagem, pj.telhatamanho, pj.telhatamanho);
			telha[index].colisao = colisao;
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		
	}

	
	public void CarregarMapa(String ficheiro){
		
		try {
			InputStream is = getClass().getResourceAsStream(ficheiro);
			BufferedReader br = new BufferedReader(new InputStreamReader(is));
			
			int col = 0;
			int ver = 0;
			
			while(col  < pj.maxmundocoluna && ver < pj.maxmundohorizontal) {
				
				String line = br.readLine();
				
				while(col < pj.maxmundocoluna) {
					
					String numeros[] = line.split(" ");
					
					int num = Integer.parseInt(numeros[col]);
					
					mapatelha[col][ver] = num;
					col++;
					
				}
				if(col == pj.maxmundocoluna) {
					col = 0;
					ver++;
				}
				
			}
			br.close();
			
		}catch(Exception e) {
			
		}
		
	}
	
	public void draw(Graphics2D g2) {
		
		int mundocoluna = 0;
		int mundohorizontal = 0;
		
		while (mundocoluna < pj.maxmundocoluna && mundohorizontal < pj.maxmundohorizontal) {
			
			int telhanumero = mapatelha[mundocoluna][mundohorizontal];
			
			int mundoX = mundocoluna * pj.telhatamanho;
			int mundoy = mundohorizontal * pj.telhatamanho;
			int telax = mundoX - pj.jogador.mundox + pj.jogador.telax;
			int telay = mundoy - pj.jogador.mundoy + pj.jogador.telay;
			
			
			if(mundoX + pj.telhatamanho > pj.jogador.mundox - pj.jogador.telax &&
			   mundoX - pj.telhatamanho < pj.jogador.mundox + pj.jogador.telax &&
			   mundoy + pj.telhatamanho > pj.jogador.mundoy - pj.jogador.telay &&
			   mundoy - pj.telhatamanho < pj.jogador.mundoy + pj.jogador.telay) {
				
				g2.drawImage(telha[telhanumero].imagem, telax, telay, null);
				
			}
			mundocoluna++;
			
			if(mundocoluna == pj.maxmundocoluna) {
				mundocoluna = 0;
				mundohorizontal++;
			}
		}
		
	}

}
