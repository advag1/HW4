package il.ac.tau.cs.software1.starfleet.controller;

import java.util.List;

import il.ac.tau.cs.software1.starfleet.StarfleetReport;
import il.ac.tau.cs.software1.starfleet.model.*;
import il.ac.tau.cs.software1.starfleet.view.*;

/*
- The controller of Starfleet Command: it connects the model (a Fleet) with the view.
 *
- The model does not know that a view exists, and the view does not know what to do with the
- fleet. The controller is the only one that knows both: it tells the view what to show, and
- it decides what happens to the fleet when the user asks for something.
 */
public class StarfleetController {

	private Fleet fleet;
	private StarfleetView view;

	public StarfleetController(Fleet fleet, StarfleetView view) {
		this.fleet = fleet;
		this.view = view;

		// Add a listener to the fleet, and show the fleet in the view
		this.fleet.addListener(() -> refresh());

		// Set the three callbacks of the view
		this.view.setCommissionCallback(form -> commission(form));
		this.view.setDecommissionCallback(ship -> decommission(ship));
		this.view.setReportCallback(() -> report());

		refresh();
	}

	// Shows the current state of the fleet in the view: the ships, and the status line
	public void refresh() {
		List<Spaceship> ships = fleet.getShips();
		view.showShips(ships);

		int shipCount = ships.size();
		int crewCount = 0;
		int totalMaintenance = 0;
		for (Spaceship ship : ships) {
			crewCount += ship.getCrewMembers().size();
			totalMaintenance += ship.getAnnualMaintenanceCost();
		}

		view.showStatus("Ships: " + shipCount + " | Crew members: " + crewCount
				+ " | Annual maintenance cost: " + totalMaintenance);
	}

	// The user filled the "Commission Ship" form
	public void commission(ShipForm form) {
		if (form.name == null || form.name.trim().isEmpty()) {
			view.showError("A ship must have a name");
			return;
		}
		Spaceship ship = ShipFactory.create(form);
		if (!fleet.add(ship)) {
			view.showError("The fleet already has a ship named " + ship.getName());
		}
	}

	// The user asked to decommission the given ship (null if no ship was selected)
	public void decommission(Spaceship ship) {
		if (ship == null) {
			view.showError("No ship is selected");
			return;
		}
		fleet.remove(ship);
	}

	// The user asked for the official fleet report
	public void report() {
		view.showReport(StarfleetReport.create(fleet.getShips()));
	}
}