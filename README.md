# 🧩 Model-Driven Engineering – Specification & Validation of Electronic Circuits

This repository contains a complete **Model-Driven Engineering (MDE)** project

The project implements a full Eclipse/EMF toolchain for the **modeling, validation, and visualization**
of electronic circuits.


## 🎯 Project Objectives

The project addresses the design of electronic circuits through three complementary viewpoints:


Each model is validated independently and then checked for **inter-model consistency**.


## 🧠 Architecture

The project relies on three EMF metamodels:

| Metamodel | Description |
|----------|-------------|
| Catalogue | Components, footprints, ports, constraints |
| Netlist | Component instances, ports, connections |
| Layout | Boards, layers, placement, tracks |


## 📁 Repository Structure

```text
Catalogue/           → EMF metamodel and generated code for Catalogue
Netlist/             → EMF metamodel and generated code for Netlist
Layout/              → EMF metamodel and generated code for Layout
examples/            → Example models and test files
photos/              → Screenshots and Sirius editor outputs
reports/             → Final project reports (French & English PDFs)
runtime-EclipseApplication/ → Eclipse runtime workspace (generated)
README.md            → This file
```

---

## 📄 Reports


The `reports/` folder contains the final project reports:

- `Rapport.pdf` – French version
- `Report.pdf` – English version

---

## 🚀 Usage

1. Open the workspace in Eclipse with EMF and Sirius plugins installed.
2. Explore the metamodels and editors in the `Catalogue/`, `Netlist/`, and `Layout/` folders.
3. Use the example models in `examples/` to test validation and visualization features.

---

## 🖼️ Screenshots

Screenshots and editor outputs are available in the `photos/` folder for reference.
docs/        → Metamodel diagrams
