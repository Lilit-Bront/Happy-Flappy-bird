package com.mygdx.game;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.mygdx.game.MyGdxGame;

// Please note that on macOS your application needs to be started with the -XstartOnFirstThread JVM argument
public class DesktopLauncher {
	public static void main(String[] arg) {
		try {
			Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
			config.setForegroundFPS(60);
			config.setWindowedMode(1280, 720); // временно укажи прямые числа
			config.setTitle("Happy Flappy Bird");
			new Lwjgl3Application(new MyGdxGame(), config);
		} catch (Exception e) {
			e.printStackTrace(); // покажет полную ошибку
		}
	}
}