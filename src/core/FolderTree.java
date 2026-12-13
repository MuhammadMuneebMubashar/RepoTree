
/*
 * Project Name: RepoTree
 * Author: Muhammad Muneeb Mubashar
 * Description: Manages the hierarchical folder structure of a repository,
 *              maintains directory references, and displays the tree structure.
 */

package core;

import util.MantainedPaths;

import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Represents and manages the complete folder hierarchy of a repository.
 * Maintains a root node, tracks directory paths, supports adding child nodes,
 * and displays the repository structure in a tree format.
 */
public class FolderTree {
    private FileNode root;
    private MantainedPaths mantainedPaths;

    /**
     * Creates a FolderTree with the specified root node.
     * Initializes the maintained paths collection.
     *
     * @param root root node of the folder hierarchy
     */
    public FolderTree(FileNode root) {
        mantainedPaths = new MantainedPaths();
        setRoot(root);
    }

    /**
     * Returns a deep copy of the root node.
     *
     * @return copied root node
     */
    public FileNode getRoot() {
        return new FileNode(root);
    }

    /**
     * Sets the root node of the folder hierarchy.
     * Clears previously maintained paths and registers the root
     * if it represents a directory.
     *
     * @param root new root node
     */
    public void setRoot(FileNode root) {
        if (root == null) {
            throw new IllegalArgumentException("Root cannot be null");
        }
        this.root = root;
        mantainedPaths.clear();
        if (root.isDirectory()) {
            mantainedPaths.addMantainedPath(root.getPath().toAbsolutePath().normalize(), root);
        }
    }

    /**
     * Displays the complete folder hierarchy in a tree format.
     * Starts displaying child nodes if the root represents a directory.
     */
    public void displayTree() {
        System.out.println(root);
        if  (root.isDirectory()) {
            displayNode(root , "");
        }
    }

    /**
     * Recursively displays the child nodes using tree connectors.
     * Identifies directories and files and maintains proper indentation.
     *
     * @param node current node whose children are displayed
     * @param prefix indentation prefix for the current tree level
     */
    private void displayNode(FileNode node, String prefix) {
        ArrayList<FileNode> children = node.getChildren();
        FileNode child;
        boolean isLast;
        String connector;
        String childPrefix;
        for (int i = 0; i < children.size(); i++) {
            child = children.get(i);
            isLast = (i == children.size() - 1);
            connector = isLast ? "└── " : "├── ";
            System.out.println(
                    prefix + connector + (child.isDirectory() ? "[DIR]  " : "[FILE] ")
                            + child.getName());
            childPrefix = prefix + (isLast ? "    " : "│   ");
            if (child.isDirectory()) {
                displayNode(child, childPrefix);
            }
        }
    }

    /**
     * Retrieves the parent directory path of the given FileNode.
     *
     * @param fileNode node whose parent path is required
     * @return parent directory path
     */
    private Path getParentPath(FileNode fileNode) {
        return fileNode.getPath().getParent();
    }

    /**
     * Adds a child node to its corresponding parent directory.
     * Finds the parent using its normalized absolute path.
     * Registers the child in maintained paths if it is a directory.
     *
     * @param child node to add to the folder hierarchy
     */
    public void addChild(FileNode child) {
        if (child == null) {
            throw new IllegalArgumentException("Cannot add null child");
        }
        FileNode parentNode = mantainedPaths.getPathFileNode(getParentPath(child).toAbsolutePath().normalize());
        if (parentNode == null) {
            throw new IllegalArgumentException("Parent node not found in MantainedPaths");
        }
        parentNode.addChild(child);
        if (child.isDirectory()) {
            mantainedPaths.addMantainedPath(child.getPath().toAbsolutePath().normalize(), child);
        }
    }
}
