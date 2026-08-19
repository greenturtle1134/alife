package display;

import java.awt.Graphics;

import javax.swing.JPanel;

import physics.World;

/**
 * A JPanel that displays a view of a World
 */
public class DisplayPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	
	protected World world;
	protected double x;
	protected double y;
	protected double zoom;

	public DisplayPanel(World world, double x, double y, double zoom) {
		super();
		
		this.world = world;
		this.x = x;
		this.y = y;
		this.zoom = zoom;
	}

	public World getWorld() {
		return world;
	}
	
	/**
	 * Returns the DrawContext for the panel's current state
	 * @param g - Graphics object to wrap
	 * @return DrawContext object wrapping it
	 */
	public DrawContext drawContext(Graphics g) {
		return new DrawContext(g, this.zoom, this.zoom > 1);
	}
	
	/**
	 * Runs the world for a number of steps, then refreshes the panel.
	 * @param n - number of steps to take
	 */
	public void step(int n) {
		for (int i = 0; i<n; i++) {
			this.world.tick();
		}
		this.refresh();
	}
	
	/**
	 * Updates the panel after steps are taken.
	 * In the base class just calls repaint();
	 */
	public void refresh() {
		this.repaint();
	}
	
	public void paintComponent(Graphics g) {
			super.paintComponent(g);
	
			g.translate((int) this.x, (int) this.y);
			world.draw(this.drawContext(g));
	}
}