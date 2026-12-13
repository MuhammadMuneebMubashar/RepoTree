package core;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Collectors;

class FileNode{
    private String name;
    private boolean isDirectory;
    private Path path;
    private ArrayList<FileNode> children;
    public FileNode(String name , boolean isDirectory , Path path) {
        setName(name);
        setDirectory(isDirectory);
        setPath(path);
        this.children = new ArrayList<>();
    }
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
    public void setChildren(ArrayList<FileNode> children) {
        this.children = children;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if (name == null){
            throw new NullPointerException("File Name cannot be null");
        }
        if (name.isBlank()) {
            throw new IllegalArgumentException("Empty File Name");
        }
        this.name = name;
    }
    public boolean isDirectory() {
        return isDirectory;
    }
    public void setDirectory(boolean isDirectory) {
        this.isDirectory = isDirectory;
    }
    public Path getPath() {
        return path;
    }
    public void setPath(Path path) {
        if  (path == null) {
            throw new IllegalArgumentException("File Path cannot be null");
        }
        this.path = path;
    }
    public ArrayList<FileNode> getChildren() {
        if (getChildren() == null) {
            return new ArrayList<>();
        }
        return this.children.stream()
                .map(FileNode::new)
                .collect(Collectors.toCollection(ArrayList::new));
    }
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
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FileNode fileNode = (FileNode) o;
        return getPath().equals(fileNode.getPath());
    }
    @Override
    public String toString() {
        return getName() + " " + getPath().toString();
    }
}