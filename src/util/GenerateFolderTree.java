/*
 * Project Name: RepoTree
 * Author: Muhammad Muneeb Mubashar
 * Description: Generates a FolderTree from a given directory by traversing
 *              its files and subdirectories recursively.
 */

package util;

import core.FileNode;
import core.FolderTree;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

/**
 * Generates a FolderTree by scanning a directory and its contents.
 * Creates FileNode objects for files and directories and adds them
 * to their corresponding parent directories.
 */
public class GenerateFolderTree {

    /**
     * Generates a folder hierarchy from the given starting directory.
     *
     * @param startDir directory from which traversal begins
     * @return generated FolderTree containing files and directories
     * @throws IOException if an error occurs while accessing the directory
     */
    public FolderTree generate(Path startDir) throws IOException {
        FileNode mainDirectory = new FileNode(
                startDir.getFileName().toString(), true, startDir
        );

        FolderTree folderTree = new FolderTree(mainDirectory);

        try (Stream<Path> stream = Files.walk(startDir)) {
            List<Path> allPaths = stream.toList();

            for (Path path : allPaths) {
                if (path.equals(startDir)) {
                    continue;
                }

                folderTree.addChild(
                        new FileNode(
                                path.getFileName().toString(),
                                Files.isDirectory(path),
                                path
                        )
                );
            }
        }

        return folderTree;
    }
}