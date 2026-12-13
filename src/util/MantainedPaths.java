
/*
 * Project Name: RepoTree
 * Author: Muhammad Muneeb Mubashar
 * Description: Maintains a collection of filesystem paths and their
 *              corresponding FileNode objects for quick lookup.
 */

package util;

import core.FileNode;
import java.nio.file.Path;
import java.util.HashMap;

/**
 * Manages filesystem paths and their associated FileNode objects.
 * Uses a HashMap to store and retrieve nodes based on their paths.
 */
public class MantainedPaths{
    private HashMap<Path, FileNode> mantainedPaths;

    /**
     * Initializes an empty HashMap for maintaining paths and FileNode objects.
     */
    public MantainedPaths(){
        mantainedPaths = new HashMap<>();
    }

    /**
     * Removes all stored path and FileNode entries.
     */
    public void clear(){
        mantainedPaths.clear();
    }

    /**
     * Adds a filesystem path and its associated FileNode to the collection.
     * Rejects paths that already exist in the collection.
     *
     * @param path filesystem path to store
     * @param fileNode FileNode associated with the path
     */
    public void addMantainedPath(Path path , FileNode fileNode){
        if (mantainedPaths.containsKey(path)){
            throw new IllegalArgumentException("Duplicate FileNode Entry");
        }
        mantainedPaths.put(path , fileNode);
    }

    /**
     * Retrieves the FileNode associated with the given filesystem path.
     * Returns null if the path does not exist in the collection.
     *
     * @param path filesystem path to search for
     * @return associated FileNode, or null if no entry exists
     */
    public FileNode getPathFileNode(Path path){
        return mantainedPaths.getOrDefault(path, null);
    }
}
