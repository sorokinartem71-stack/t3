package ru.networkplan;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.Locale;

public class ObjWriter {

    public void write(Model model, String filePath) throws IOException {
        if (model == null) throw new IllegalArgumentException("Model cannot be null");
        if (filePath == null || filePath.isBlank())
            throw new IllegalArgumentException("File path cannot be null or empty");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            write(model, writer);
        }
    }

    public void write(Model model, Writer writer) throws IOException {
        if (model == null) throw new IllegalArgumentException("Model cannot be null");
        if (writer == null) throw new IllegalArgumentException("Writer cannot be null");

        List<Vertex> vertices = model.getVertices();
        if (vertices != null) {
            for (Vertex v : vertices) {
                writer.write(String.format(Locale.US, "v %.6f %.6f %.6f%n",
                        v.getX(), v.getY(), v.getZ()));
            }
        }

        List<TextureVertex> textureVertices = model.getTextureVertices();
        if (textureVertices != null) {
            for (TextureVertex vt : textureVertices) {
                writer.write(String.format(Locale.US, "vt %.6f %.6f%n",
                        vt.getU(), vt.getV()));
            }
        }

        List<Normal> normals = model.getNormals();
        if (normals != null) {
            for (Normal n : normals) {
                writer.write(String.format(Locale.US, "vn %.6f %.6f %.6f%n",
                        n.getX(), n.getY(), n.getZ()));
            }
        }

        List<Face> faces = model.getFaces();
        if (faces != null) {
            for (Face face : faces) {
                StringBuilder sb = new StringBuilder("f");
                for (FaceVertex fv : face.getVertices()) {
                    sb.append(" ");
                    appendFaceVertex(sb, fv);
                }
                sb.append(System.lineSeparator());
                writer.write(sb.toString());
            }
        }

        writer.flush();
    }

    private void appendFaceVertex(StringBuilder sb, FaceVertex fv) {
        sb.append(fv.getVertexIndex());
        boolean hasTexture = fv.getTextureIndex() != null;
        boolean hasNormal = fv.getNormalIndex() != null;

        if (hasTexture || hasNormal) {
            sb.append("/");
            if (hasTexture) sb.append(fv.getTextureIndex());
            if (hasNormal) sb.append("/").append(fv.getNormalIndex());
        }
    }
}