package com.fba.elements;

public class Component {
	
	public int x, y, width, height;
	
    public Component(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
	}
    
    public Component() { this(0, 0, 0, 0); }

	public boolean contains(int X, int Y) {
        
        if ((width | height) < 0 || (X < x || Y < y)) return false; 
        
        int w = width + x;
        int h = height + y;
        
        //    overflow || intersect
        return ((w < x || w > X) &&
                (h < y || h > Y));
    }
	
    public boolean contains(int X, int Y, int W, int H) {
		
		if ((width | height | W | H) <= 0 || (X < x || Y < y))  return false;
		
		int tw = width + x;
		int th = height + y;
		int ew = W + X;
        int eh = H + Y;
        
        //      overflow ?        intersect     :        normal       
		return (ew >= X) ? (tw >= x && ew > tw) : (tw >= x || ew > tw) &&
			   (eh >= Y) ? (th >= y && eh > th) : (th >= y || eh > th);
	}

	public boolean intersects(int X, int Y, int W, int H) {
        
        if ( (W | H | width | height) <= 0) return false;
        
        int rw = W + X;
        int rh = H + Y;
        int tw = width + x;
        int th = height + y;
        
        //     overflow || intersect
        return ((rw < X || rw > x) &&
                (rh < Y || rh > y) &&
                (tw < x || tw > X) &&
                (th < y || th > Y));
    }

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}
	
}