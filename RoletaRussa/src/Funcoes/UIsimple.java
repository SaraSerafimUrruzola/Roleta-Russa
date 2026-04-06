/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Funcoes;

/**
 *
 * @author sarau
 */
public class UIsimple {
    String iconpath;
    String text;
    String bullets;
    String score;
    String button;

    public String getIconpath() {
        return iconpath;
    }

    public void setIconpath(String iconpath) {
        this.iconpath = iconpath;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getBullets() {
        return bullets;
    }

    public void setBullets(String bullets) {
        this.bullets = bullets;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public String getButton() {
        return button;
    }

    public void setButton(String button) {
        this.button = button;
    }

    public UIsimple() {
    }

    public UIsimple(String iconpath, String text, String bullets, String score, String button) {
        this.iconpath = iconpath;
        this.text = text;
        this.bullets = bullets;
        this.score = score;
        this.button = button;
    }
}
