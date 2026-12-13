/*
 * Project Name: RepoTree
 * Author: Muhammad Muneeb Mubashar
 * Description: Entry point of the RepoTree application.
 *              Accepts a directory path through command-line arguments
 *              or user input and displays its folder structure.
 */

package main;

import core.FolderTree;
import util.GenerateFolderTree;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

/**
 * Starts the RepoTree application.
 * Accepts directory paths from command-line arguments or user input
 * and coordinates folder tree generation and display.
 */
public class Main {

    /**
     * Application entry point.
     * Uses command-line arguments when provided; otherwise asks
     * the user to enter a directory path.
     *
     * @param args command-line arguments containing the directory path
     * @throws IOException if an error occurs during directory traversal
     */
    public static void main(String[] args) throws IOException {

        Path startDir;
        String input;

        if (args.length > 0) {
            input = args[0].trim();
        } else {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter directory path: ");
            input = scanner.nextLine().trim();
        }
        input = input.replaceAll("^\"|\"$", "");
        startDir = Paths.get(input);
        if (!Files.exists(startDir)) {
            System.out.println("Directory does not exist: " + startDir);
            return;
        }

        if (!Files.isDirectory(startDir)) {
            System.out.println(startDir.getFileName());
            return;
        }

        GenerateFolderTree generator = new GenerateFolderTree();
        FolderTree folderTree = generator.generate(startDir);

        folderTree.displayTree();
    }
}