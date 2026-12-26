package ru.networkplan;

public class FaceVertex {
    private final int vertexIndex;
    private final Integer textureIndex;
    private final Integer normalIndex;

    public FaceVertex(int vertexIndex, Integer textureIndex, Integer normalIndex) {
        this.vertexIndex = vertexIndex;
        this.textureIndex = textureIndex;
        this.normalIndex = normalIndex;
    }
    public int getVertexIndex() { return vertexIndex; }
    public Integer getTextureIndex() { return textureIndex; }
    public Integer getNormalIndex() { return normalIndex; }
}