
/*
 * Project Name: RepoTree
 * Author: Muhammad Muneeb Mubashar
 * Description: Represents individual files and directories in a repository
 *              and maintains their hierarchical relationships.
 */

package core;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Represents a file or directory in the repository structure.
 * Stores its name, type, path, and child nodes.
 * Supports copying, accessing, and managing child nodes.
 */
public class FileNode{
    private String name;
    private boolean isDirectory;
    private Path path;
    private ArrayList<FileNode> children;

    /**
     * Creates a FileNode with the given name, type, and path.
     * Initializes an empty list of children.
     */
    public FileNode(String name , boolean isDirectory , Path path) {
        setName(name);
        setDirectory(isDirectory);
        setPath(path);
        this.children = new ArrayList<>();
    }

    /**
     * Creates a deep copy of another FileNode.
     * Copies all child nodes recursively.
     */
    public FileNode(FileNode other) {
        setName(other.getName());
        setDirectory(other.isDirectory());
        setPath(other.getPath());
        if (other.getChildren() != null) {
            setChildren(other.getChildren().stream()
                    .map(FileNode::new)
                    .collect(Collectors.toCollection(ArrayList::new)));
        } else {
            setChildren(new ArrayList<>());
        }
    }

    /**
     * Sets the child nodes of this directory.
     *
     * @param children list of child nodes
     */
    public void setChildren(ArrayList<FileNode> children) {
        if (isDirectory) {
            this.children = children;
        }else{
            throw new IllegalArgumentException("Cannot set children for a file node");
        }
    }

    /**
     * Returns the name of this file or directory.
     *
     * @return node name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of this node.
     * Rejects null or blank names.
     *
     * @param name new node name
     */
    public void setName(String name) {
        if (name == null){
            throw new NullPointerException("File Name cannot be null");
        }
        if (name.isBlank()) {
            throw new IllegalArgumentException("Empty File Name");
        }
        this.name = name;
    }

    /**
     * Checks whether this node represents a directory.
     *
     * @return true if the node is a directory
     */
    public boolean isDirectory() {
        return isDirectory;
    }

    /**
     * Sets whether this node represents a directory.
     *
     * @param isDirectory directory status
     */
    public void setDirectory(boolean isDirectory) {
        this.isDirectory = isDirectory;
    }

    /**
     * Returns the filesystem path of this node.
     *
     * @return node path
     */
    public Path getPath() {
        return path;
    }

    /**
     * Sets the filesystem path of this node.
     * Rejects null paths.
     *
     * @param path filesystem path
     */
    public void setPath(Path path) {
        if  (path == null) {
            throw new IllegalArgumentException("File Path cannot be null");
        }
        this.path = path;
    }

    /**
     * Returns a copied list of the child nodes.
     *
     * @return list containing copies of child nodes
     */
    public ArrayList<FileNode> getChildren() {
        if (this.children == null) {
            return new ArrayList<>();
        }
        return this.children.stream()
                .map(FileNode::new)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    /**
     * Adds a child node to this directory.
     * Rejects files, null children, and duplicate children.
     *
     * @param child node to add
     */
    public void addChild(FileNode child) {
        if (! isDirectory()) {
            throw new IllegalArgumentException("File cannot have children");
        }
        if (child == null) {
            throw new IllegalArgumentException("Cannot add null child");
        }
        if (children.contains(child)) {
            throw new IllegalArgumentException("Child already exists");
        }
        children.add(child);
    }

    /**
     * Compares two FileNode objects using their filesystem paths.
     *
     * @param o object to compare
     * @return true if both nodes have the same path
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FileNode fileNode = (FileNode) o;
        return getPath().equals(fileNode.getPath());
    }

    /**
     * Returns the node name and filesystem path as a string.
     *
     * @return formatted node information
     */
    @Override
    public String toString() {
        return getName() + " " + getPath().toString();
    }
}
