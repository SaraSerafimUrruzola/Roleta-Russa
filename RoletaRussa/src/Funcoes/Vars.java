/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Funcoes;

/**
 *
 * @author sarau
 */
public class Vars {
    int bullets;
    int vitorias;
    int derrotas;
    String placeholder;
    Boolean endgame;

    public Vars() {
    }

    public int getBullets() {
        return bullets;
    }

    public void setBullets(int bullets) {
        this.bullets = bullets;
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }

    public String getPlaceholder() {
        return placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }

    public Boolean getEndgame() {
        return endgame;
    }

    public void setEndgame(Boolean endgame) {
        this.endgame = endgame;
    }

    public Vars(int bullets, int vitorias, int derrotas, String placeholder, Boolean endgame) {
        this.bullets = bullets;
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.placeholder = placeholder;
        this.endgame = false;
    }

    
}
