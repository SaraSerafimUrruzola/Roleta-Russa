/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Funcoes;

import Funcoes.Vars;
import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author sarau
 */
public class GameLoop {

    Vars var;
    Random randNum = new Random();
    int chamber;
    int jerechoice;
    Boolean shoot;
    Boolean played;
    UIsimple ui;

    public GameLoop() {}

    public Random getRandNum() {
        return randNum;
    }

    public void setRandNum(Random randNum) {
        this.randNum = randNum;
    }

    public int getChamber() {
        return chamber;
    }

    public void setChamber(int chamber) {
        this.chamber = chamber;
    }

    public int getJerechoice() {
        return jerechoice;
    }

    public void setJerechoice(int jerechoice) {
        this.jerechoice = jerechoice;
    }

    public Boolean getShoot() {
        return shoot;
    }

    public void setShoot(Boolean shoot) {
        this.shoot = shoot;
    }

    public Boolean getPlayed() {
        return played;
    }

    public void setPlayed(Boolean played) {
        this.played = played;
    }

    public GameLoop(int chamber, int jerechoice, Boolean shoot, Boolean played) {
        this.chamber = 0;
        this.jerechoice = 0;
        this.shoot = false;
        this.played = false;
    }

    public void PlayerRoll(Vars var, UIsimple ui) {
        played = true;
        chamber = 0;
        while (chamber == 0) {
            chamber = randNum.nextInt(7);
        }
        if ((chamber == 1) || (chamber <= var.getBullets())) {
            ui.setIconpath("ded");
            var.setEndgame(true);
            var.setBullets(var.getBullets() - 1);
            ui.setBullets("Balas: " + var.getBullets());
            var.setVitorias(var.getVitorias() + 1);
            var.setDerrotas(var.getDerrotas() + 0);
            ui.setText("VOCÊ VENCEU!");
        } else {
            ui.setIconpath("fine");
            var.setBullets(var.getBullets());
            ui.setBullets("Balas: " + var.getBullets());
            var.setVitorias(var.getVitorias() + 0);
            var.setDerrotas(var.getDerrotas() + 0);
            ui.setText("ROLETA RUSSA");
        }

        ui.setScore("Pontuação: " + var.getVitorias() + "x" + var.getDerrotas());

        shoot = false;
        ui.setButton("Próximo");
    }

    public void JereRoll(Vars var, UIsimple ui) {
        played = false;
        ui.setText("JEREMIAS ESTÁ ESCOLHENDO...");

        jerechoice = 0;

        while (jerechoice == 0) {
            jerechoice = randNum.nextInt(7);
        }
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            JOptionPane.showMessageDialog(null, "Houve um erro.");
        }
        played = true;
        while (chamber == 0) {
            chamber = randNum.nextInt(7);
        }
        if ((chamber == 1) || (chamber <= jerechoice)) {
            var.setEndgame(true);
            jerechoice = (jerechoice - 1);
            ui.setBullets("Balas: " + jerechoice);
            var.setVitorias(var.getVitorias() + 0);
            var.setDerrotas(var.getDerrotas() + 1);
            ui.setText("JEREMIAS VENCEU!");
        } else {
            ui.setIconpath("fine");
            jerechoice = (jerechoice);
            ui.setBullets("Balas: " + jerechoice);
            var.setVitorias(var.getVitorias() + 0);
            var.setDerrotas(var.getDerrotas() + 0);
            ui.setText("ROLETA RUSSA");
        }

        ui.setScore("Pontuação: " + var.getVitorias() + "x" + var.getDerrotas());

        shoot = true;
        ui.setButton("Atirar");
    }

    public void DeathReset(Vars var) {
        var.setEndgame(false);
    }

    public void TurnReset() {
        played = false;
    }
}
