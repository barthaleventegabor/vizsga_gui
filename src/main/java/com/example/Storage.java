package com.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {

	private final File file;

	public Storage() {
		file = new File("chef_koltsegek_2025.csv");
	}

	public List<Koltseg> loadKoltsegek() throws IOException {
		List<Koltseg> koltsegek = new ArrayList<>();

		if (!file.exists()) {
			writeKoltsegek(koltsegek);
			return koltsegek;
		}

		try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8)) {
			if (scanner.hasNextLine()) {
				scanner.nextLine();
			}

			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				if (line.isBlank()) {
					continue;
				}

				String[] data = line.split(";", -1);
				if (data.length < 6) {
					continue;
				}

				try {
					Koltseg koltseg = new Koltseg(
						Integer.valueOf(data[0]),
						data[1],
						LocalDate.parse(data[2]),
						data[3],
						Double.valueOf(data[4]),
						data[5]
					);
					koltsegek.add(koltseg);
				} catch (RuntimeException e) {
				}
			}
		}

		return koltsegek;
	}

	public void writeKoltsegek(List<Koltseg> koltsegek) throws IOException {
		try (FileWriter writer = new FileWriter(file, StandardCharsets.UTF_8)) {
			writer.write("id;chefname;datum;kategoria;osszeg;megjegyzes\n");

			for (Koltseg koltseg : koltsegek) {
				writer.write(koltseg.getId() + ";");
				writer.write(koltseg.getChefname() + ";");
				writer.write(koltseg.getDatum() + ";");
				writer.write(koltseg.getKategoria() + ";");
				writer.write(koltseg.getOsszeg() + ";");
				writer.write((koltseg.getMegjegyzes() == null ? "" : koltseg.getMegjegyzes()) + "\n");
			}
		}
	}
}
