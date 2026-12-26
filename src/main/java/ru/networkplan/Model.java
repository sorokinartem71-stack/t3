package ru.networkplan;

import java.util.ArrayList;
import java.util.List;

public class Model {
    private List<Vertex> vertices = new ArrayList<>();
    private List<TextureVertex> textureVertices = new ArrayList<>();
    private List<Normal> normals = new ArrayList<>();
    private List<Face> faces = new ArrayList<>();

    public List<Vertex> getVertices() { return vertices; }
    public void setVertices(List<Vertex> v) { this.vertices = v; }
    public List<TextureVertex> getTextureVertices() { return textureVertices; }
    public void setTextureVertices(List<TextureVertex> v) { this.textureVertices = v; }
    public List<Normal> getNormals() { return normals; }
    public void setNormals(List<Normal> n) { this.normals = n; }
    public List<Face> getFaces() { return faces; }
    public void setFaces(List<Face> f) { this.faces = f; }
}