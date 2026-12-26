package ru.networkplan;

import java.util.List;

public class Face {
    private final List<FaceVertex> vertices;

    public Face(List<FaceVertex> vertices) {
        this.vertices = vertices;
    }
    public List<FaceVertex> getVertices() { return vertices; }
}