package com.tilldawn.Model;

import com.tilldawn.Model.TextKey;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class LocalizationManager {
    private static Map<TextKey, String> english = new HashMap<>();
    private static Map<TextKey, String> dutch = new HashMap<>();
    private static Locale currentLocale = Locale.ENGLISH;

    static {
        english.put(TextKey.TITLE_MAIN, "Main Menu");
        english.put(TextKey.SIGNUP, "Sign Up");
        english.put(TextKey.USERNAME, "Username");
        english.put(TextKey.PASSWORD, "Password");
        english.put(TextKey.SCORE, "Score");
        english.put(TextKey.KILLS, "Kills");
        english.put(TextKey.SURVIVAL_TIME, "Survival Time");
        english.put(TextKey.SORT_USERNAME, "Sort by Username");
        english.put(TextKey.SORT_SCORE, "Sort by Score");
        english.put(TextKey.SORT_KILLS, "Sort by Kills");
        english.put(TextKey.SORT_TIME, "Sort by Time");
        english.put(TextKey.HEROES_INFO, "(SHANA): HP: 400, Speed: 4\n(DIAMOND): HP: 700, Speed: 1\n(SCARLET): HP: 300, Speed: 5\n(LILITH): HP: 500, Speed: 3\n(DASHER): HP: 200, Speed: 10");
        english.put(TextKey.CONTROL_KEYS, "● W/A/S/D: Move\n● Space: Auto Aim\n● Left Click: Shoot\n● P: Pause Menu");
        english.put(TextKey.CHEAT_CODES_DESC, "Press L: Add to level\nPress Q: Kill all enemies\nPress M: Trigger boss fight\nPress T: Skip to final minute\nPress V: Gain lives");
        english.put(TextKey.ABILITY_EFFECTS, "● VITALITY – Increases HP\n● DAMAGER – +25% weapon damage\n● PROCREASE – Extra projectile\n● AMOCREASE – +5 bullet max\n● SPEEDY – Double speed");
        english.put(TextKey.YOU_WON, "YOU WON!");
        english.put(TextKey.GAME_OVER, "☠ GAME OVER ☠");
        english.put(TextKey.GUEST, "guest");


        dutch.put(TextKey.TITLE_MAIN, "Hoofdmenu");
        dutch.put(TextKey.SIGNUP, "Registreren");
        dutch.put(TextKey.USERNAME, "Gebruikersnaam");
        dutch.put(TextKey.PASSWORD, "Wachtwoord");
        dutch.put(TextKey.SCORE, "Score");
        dutch.put(TextKey.KILLS, "Doden");
        dutch.put(TextKey.SURVIVAL_TIME, "Overlevingstijd");
        dutch.put(TextKey.SORT_USERNAME, "Sorteren op gebruikersnaam");
        dutch.put(TextKey.SORT_SCORE, "Sorteren op score");
        dutch.put(TextKey.SORT_KILLS, "Sorteren op doden");
        dutch.put(TextKey.SORT_TIME, "Sorteren op tijd");
        dutch.put(TextKey.HEROES_INFO, "(SHANA): HP: 400, Snelheid: 4\n(DIAMOND): HP: 700, Snelheid: 1\n(SCARLET): HP: 300, Snelheid: 5\n(LILITH): HP: 500, Snelheid: 3\n(DASHER): HP: 200, Snelheid: 10");
        dutch.put(TextKey.CONTROL_KEYS, "● W/A/S/D: Bewegen\n● Spatie: Auto mikken\n● Linkerklik: Schieten\n● P: Pauzeren");
        dutch.put(TextKey.CHEAT_CODES_DESC, "Druk op L: Verhoog niveau\nDruk op Q: Dood alle vijanden\nDruk op M: Activeer eindbaas\nDruk op T: Ga naar laatste minuut\nDruk op V: Meer levens");
        dutch.put(TextKey.ABILITY_EFFECTS, "● VITALITEIT – Verhoogt HP\n● SCHADER – +25% wapen schade\n● EXTRA PROJECTIEL – Extra kogel\n● MEER MUNITIE – +5 kogels max\n● SNEL – Dubbele snelheid");
        dutch.put(TextKey.YOU_WON, "JE HEBT GEWONNEN!");
        dutch.put(TextKey.GAME_OVER, "☠ GAME OVER ☠");

        english.put(TextKey.SECURITY_QUESTION, "How many siblings do you have?");
        dutch.put(TextKey.SECURITY_QUESTION, "Beveiligingsvraag");

        english.put(TextKey.SETTING, "Settings");
        dutch.put(TextKey.SETTING, "Instellingen");

        english.put(TextKey.RELOAD, "Reload");
        dutch.put(TextKey.RELOAD, "Herladen");

        english.put(TextKey.SFX, "Sound Effects");
        dutch.put(TextKey.SFX, "Geluidseffecten");

        english.put(TextKey.APPLY, "Apply");
        dutch.put(TextKey.APPLY, "Toepassen");

        english.put(TextKey.WASD, "WASD Keys");
        dutch.put(TextKey.WASD, "WASD-toetsen");

        english.put(TextKey.COLOR, "Color");
        dutch.put(TextKey.COLOR, "Kleur");

        english.put(TextKey.MUSIC, "Music");
        dutch.put(TextKey.MUSIC, "Muziek");

        english.put(TextKey.KEY_BINDINGS, "Key Bindings");
        dutch.put(TextKey.KEY_BINDINGS, "Toetsenbindingen");

        english.put(TextKey.GAME_COLOUR, "Game Colour");
        dutch.put(TextKey.GAME_COLOUR, "Spelkleur");

        english.put(TextKey.VOLUME, "Volume");
        dutch.put(TextKey.VOLUME, "Volume");

        english.put(TextKey.BACK, "Back");
        dutch.put(TextKey.BACK, "Terug");

        english.put(TextKey.CHANGE_USERNAME, "Change Username");
        dutch.put(TextKey.CHANGE_USERNAME, "Gebruikersnaam Wijzigen");

        english.put(TextKey.CHANGE_PASSWORD, "Change Password");
        dutch.put(TextKey.CHANGE_PASSWORD, "Wachtwoord Wijzigen");

        english.put(TextKey.DELETE_ACCOUNT, "Delete Account");
        dutch.put(TextKey.DELETE_ACCOUNT, "Account Verwijderen");

        english.put(TextKey.UPLOAD_AVATAR, "Upload Avatar");
        dutch.put(TextKey.UPLOAD_AVATAR, "Avatar Uploaden");

        english.put(TextKey.PREGAME_MENU, "Pregame Menu");
        dutch.put(TextKey.PREGAME_MENU, "Voorafgaand Spelmenu");

        english.put(TextKey.PLAY, "Play");
        dutch.put(TextKey.PLAY, "Spelen");

        english.put(TextKey.PAUSED, "Paused");
        dutch.put(TextKey.PAUSED, "Gepauzeerd");

        english.put(TextKey.RESUME, "Resume");
        dutch.put(TextKey.RESUME, "Hervatten");

        english.put(TextKey.SHOW_CHEATS, "Show Cheat Codes");
        dutch.put(TextKey.SHOW_CHEATS, "Toon Cheats");

        english.put(TextKey.TOGGLE_BLACK_WHITE, "Toggle Black & White");
        dutch.put(TextKey.TOGGLE_BLACK_WHITE, "Zwart-Wit Wisselen");

        english.put(TextKey.GIVE_UP_EXIT, "Give Up and Exit");
        dutch.put(TextKey.GIVE_UP_EXIT, "Opgeven en Afsluiten");

        english.put(TextKey.SAVE_EXIT, "Save Game and Exit");
        dutch.put(TextKey.SAVE_EXIT, "Spel Opslaan en Afsluiten");

        english.put(TextKey.PRE_GAME, "Pre-Game");
        dutch.put(TextKey.PRE_GAME, "Voorafgaand Spel");

        english.put(TextKey.SCOREBOARD, "Scoreboard");
        dutch.put(TextKey.SCOREBOARD, "Scorebord");

        english.put(TextKey.TALENT, "Talent");
        dutch.put(TextKey.TALENT, "Talent");

        english.put(TextKey.LOGOUT, "Logout");
        dutch.put(TextKey.LOGOUT, "Uitloggen");

        english.put(TextKey.FORGOT_PASSWORD, "Forgot Password?");
        dutch.put(TextKey.FORGOT_PASSWORD, "Wachtwoord Vergeten?");

        english.put(TextKey.ANSWER_TO_SECURITY_QUESTION, "Answer to Security Question:");
        dutch.put(TextKey.ANSWER_TO_SECURITY_QUESTION, "Antwoord op Beveiligingsvraag:");

        english.put(TextKey.NEW_PASSWORD, "New Password");
        dutch.put(TextKey.NEW_PASSWORD, "Nieuw Wachtwoord");

        english.put(TextKey.CHEAT_CODES, "Cheat Codes");
        dutch.put(TextKey.CHEAT_CODES, "Cheatcodes");

        english.put(TextKey.PRESS_L, "Press L to Level Up");
        dutch.put(TextKey.PRESS_L, "Druk op L om te levelen");

        english.put(TextKey.PRESS_Q, "Press Q to Kill All");
        dutch.put(TextKey.PRESS_Q, "Druk op Q om alles te doden");

        english.put(TextKey.PRESS_M, "Press M for Boss Fight");
        dutch.put(TextKey.PRESS_M, "Druk op M voor eindbaas");

        english.put(TextKey.PRESS_T, "Press T to Skip Time");
        dutch.put(TextKey.PRESS_T, "Druk op T om tijd over te slaan");

        english.put(TextKey.PRESS_V, "Press V for Extra Lives");
        dutch.put(TextKey.PRESS_V, "Druk op V voor extra levens");

        english.put(TextKey.SHOW_UNLOCKED_ABILITIES, "Show Unlocked Abilities");
        dutch.put(TextKey.SHOW_UNLOCKED_ABILITIES, "Toon Ontgrendelde Vaardigheden");

        english.put(TextKey.UNLOCKED_ABILITIES, "Unlocked Abilities");
        dutch.put(TextKey.UNLOCKED_ABILITIES, "Ontgrendelde Vaardigheden");

        english.put(TextKey.NO_ABILITIES_UNLOCKED, "No Abilities Unlocked");
        dutch.put(TextKey.NO_ABILITIES_UNLOCKED, "Geen Vaardigheden Ontgrendeld");

        english.put(TextKey.CHOOSE_ABILITY, "Choose an Ability");
        dutch.put(TextKey.CHOOSE_ABILITY, "Kies een Vaardigheid");

        english.put(TextKey.VITALITY, "VITALITY");
        dutch.put(TextKey.VITALITY, "VITALITY");

        english.put(TextKey.DAMAGER, "DAMAGER");
        dutch.put(TextKey.DAMAGER, "DAMAGER");

        english.put(TextKey.PROCREASE, "PROCREASE");
        dutch.put(TextKey.PROCREASE, "PROCREASE");

        english.put(TextKey.AMOCREASE, "AMOCREASE");
        dutch.put(TextKey.AMOCREASE, "AMOCREASE");

        english.put(TextKey.SPEEDY, "SPEEDY");
        dutch.put(TextKey.SPEEDY, "SPEEDY");

        english.put(TextKey.HINT_MENU, "Hint Menu");
        dutch.put(TextKey.HINT_MENU, "Tip menu");

        english.put(TextKey.PLAYER_LABEL, "Player");
        dutch.put(TextKey.PLAYER_LABEL, "Speler");

        english.put(TextKey.TIME_ALIVE_LABEL, "Time Alive");
        dutch.put(TextKey.TIME_ALIVE_LABEL, "Overleefde Tijd");

        english.put(TextKey.TOTAL_KILLS_LABEL, "Total Kills");
        dutch.put(TextKey.TOTAL_KILLS_LABEL, "Totaal Doden");

        english.put(TextKey.TOTAL_POINTS_LABEL, "Total Points");
        dutch.put(TextKey.TOTAL_POINTS_LABEL, "Totaalpunten");

        english.put(TextKey.YOU_ARE_DEAD, "You are dead");
        dutch.put(TextKey.YOU_ARE_DEAD, "Je bent dood");

        english.put(TextKey.RETURNING_TO_MENU, "Returning to Main Menu...");
        dutch.put(TextKey.RETURNING_TO_MENU, "Terugkeren naar Hoofdmenu...");

        english.put(TextKey.CHOOSE_AVATAR, "Choose an Avatar");
        dutch.put(TextKey.CHOOSE_AVATAR, "Ja bent dood");

        english.put(TextKey.CONTINUE, "Continue");
        dutch.put(TextKey.CONTINUE, "Speler");


    }

    public static void setLocale(Locale locale) {
        currentLocale = locale;
    }

    public static String get(TextKey key) {
        if (currentLocale.equals(new Locale("nl"))) {
            return dutch.getOrDefault(key, english.getOrDefault(key, key.name()));
        }
        return english.getOrDefault(key, key.name());
    }
}
