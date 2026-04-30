package com.ui.framework.utils;

import com.microsoft.playwright.Playwright;

public class PlaywrightInstaller {
    
    public static void main(String[] args) {
        System.out.println("Starting Playwright browser installation...");
        System.out.println("This may take a few minutes depending on your network.");
        
        // The create() method automatically triggers the download if binaries are missing
        Playwright playwright = Playwright.create();
        playwright.close();
        
        System.out.println("Installation completed successfully!");
    }
}