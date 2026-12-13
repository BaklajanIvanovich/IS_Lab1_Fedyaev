package org.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "coordinates")
public class Coordinates {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private long x;

    @Column(nullable = false)
    private long y;

    public Coordinates() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public long getX() { return x; }
    public void setX(long x) { this.x = x; }
    public long getY() { return y; }
    public void setY(long y) { this.y = y; }
}
