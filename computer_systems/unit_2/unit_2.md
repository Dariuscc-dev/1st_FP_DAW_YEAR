# Hardware and Assembly

## Contents

- Motherboard
- CPU and microprocessors
- Main memory
- Storage and secondary memory
- Expansion cards
- Peripherals

## Motherboard

The motherboard is the printed circuit board that connects every internal component and the external peripherals.

The form factor is very important: it standardizes motherboard sizes and makes them compatible with cases and other components.

The two main market standards are:

- ATX (developed by Intel)
- ITX (developed by VIA Technologies)

Common form factors, from largest to smallest:

- E-ATX
- ATX
- Micro-ATX
- Mini-ITX

<img width="1107" height="607" alt="image" src="https://github.com/user-attachments/assets/a28bc120-c189-41c2-9877-e47bffa42ccc" />

## CPU and microprocessors

The chipset is a set of integrated circuits that helps the CPU communicate with and manage the rest of the system (memory, peripherals, etc.).

The chipset used to be split into a northbridge and a southbridge. It later evolved into a single chip that includes everything.

Today the CPU connects directly to the GPU (through PCIe) and to the RAM (through its integrated memory controller). It then connects to the chipset (Intel PCH / AMD FCH) through a dedicated link (DMI on Intel). The chipset handles the connection to the rest of the components and peripherals: SATA, NVMe (PCIe x4), USB 3.2, audio, LAN (RJ-45) and the BIOS/UEFI.

The CPU socket can be LGA, PGA or BGA.

<img width="340" height="260" alt="image" src="https://github.com/user-attachments/assets/a3ae5077-2341-4d9f-beeb-20c29b3d65d9" />

## Main memory

The motherboard has slots for RAM modules (DDR to DDR5).

Memory can work in dual-channel or quad-channel mode.

Expansion slots let us improve the capabilities of the motherboard by adding:

- SSDs
- GPUs
- Sound cards
- Network adapters

<img width="625" height="421" alt="image" src="https://github.com/user-attachments/assets/a1ae6dad-6491-4a90-936e-063425c806e5" />

Types of connectors:

- Storage connectors (like SATA or M.2)
- Video connectors (like HDMI or VGA)
- Network connectors (like Ethernet)
- Power connectors

## CPU and Microprocessors (Continued)

### Key Features and Performance
- **CPU Registers:** High-speed storage locations directly inside the CPU for temporary data access during processing.
- **Cache Memory:**
  - **L1:** Fastest and smallest.
  - **L2:** Intermediate speed and capacity.
  - **L3:** Largest capacity, but slowest among the three.
- **Performance Metrics:**
  - **Clock Frequency:** Internal speed measured in MHz or GHz.
  - **IPS / MIPS:** Instructions / Million Instructions Per Second.
  - **FLOPS:** Floating-point Operations Per Second.
- **Power and TDP:**
  - **TDP (Thermal Design Power):** Maximum heat emitted (in Watts) that the cooling system must dissipate.
- **Internal Architecture:**
  - **Cores & Threads:** Independent internal CPUs and light execution processes for simultaneous multi-tasking.
  - **32 / 64-bit Architecture:** Register width and memory address space.

### Architecture Types and Manufacturers
- **CISC (Intel / AMD x86):**
  - Complex and variable-length instructions.
  - Fewer internal registers.
  - Traditionally higher power consumption (higher TDP).
- **RISC (ARM / Qualcomm / Apple Silicon):**
  - Simple and fixed-length instructions.
  - Many internal registers.
  - Highly power-optimized (lower TDP).
- **Manufacturers:**
  - **Intel:** Founded in 1968; created the x86 architecture and released the first commercial microprocessor (Intel 4004) in 1971.
  - **AMD:** Founded in 1969; second largest x86 provider (entered x86 market in 1975 with the AM9080).

---

## Main Memory

### Memory Hierarchy
1. **CPU Registers** (Highest speed/cost, lowest capacity).
2. **CPU Cache (L1, L2, L3)** (SRAM).
3. **Main Memory (RAM)** (DRAM, volatile).
4. **Secondary Storage** (SSD / HDD, non-volatile).
5. **Network / Cloud Storage** (NAS, SAN, Cloud).

### RAM Performance Parameters
- **Bus Width:** Amount of data transferred in each transfer cycle (64 bits per channel on modern RAM).
- **CAS Latency (CL):** Response time delay to a CPU command (measured in clock cycles).
- **DRAM vs. SRAM:**
  - **DRAM (Dynamic RAM):** Requires continuous data refreshing; used for main system memory.
  - **SRAM (Static RAM):** No refresh needed, extremely fast but expensive; used for Cache.

### Non-Volatile Memory Types (ROM)
- **ROM:** Factory-written.
- **PROM:** Programmable once.
- **EPROM:** Erasable via UV light.
- **EEPROM:** Electrically erasable and programmable.

---

## Storage and Secondary Memory

### Characteristics
- Non-volatile, high capacity, slower than primary memory, but with a significantly lower cost per GB.

### Storage Technologies
- **HDD (Magnetic):** Mechanical drive organized by tracks, sectors, and cylinders. Typical speeds range from 3,200 to 15,000 RPM.
- **SSD (Solid State):** Zero moving parts; uses Flash memory cells (SLC, MLC, TLC, QLC). Lifespan is measured in **TBW** (*Terabytes Written*).
- **NVMe Protocol:** Ultra-fast M.2 drives connected directly to the PCIe bus, bypassing SATA bottleneck limits.
- **Optical Storage:**
  - **CD:** Red laser (780 nm), typical capacity ~700 MB.
  - **DVD:** Red laser (650 nm), capacity from 4.7 GB to 8.5 GB.
  - **Blu-ray:** Blue-violet laser (405 nm), capacity from 25 GB to 100 GB+.

### Networked Storage Architectures
- **DAS (Direct-Attached Storage):** Local disk attached directly to the PC.
- **NAS (Network-Attached Storage):** Dedicated local network file server; ideal for backups.
- **SAN (Storage Area Network):** Dedicated high-speed block-level network (Fibre Channel) used in virtualization and cloud environments.

---

## Expansion Cards
- **Graphics Cards (GPU):** Parallel processing hardware with its own GPU core and dedicated memory (GDDR).
- **Other Cards:** Network interface cards (Ethernet / Wi-Fi), Sound cards, Multimedia capture cards, and Port expansion cards (USB, SATA).

---

## Peripherals
- **Input Devices:** Mechanical keyboard, optical mouse, scanner.
- **Output Devices:** OLED monitor, speakers, laser printer.
- **Mixed Input/Output (I/O) Devices:** External NVMe SSD, Wi-Fi router, touch screen.
---

## Reference Tables

### Motherboard form factors

| Form factor | Size | Main use |
| :--- | :--- | :--- |
| E-ATX | 30.5 × 33 cm | Servers and workstations (several CPUs, more RAM) |
| ATX | 30.5 × 22.4 cm | Standard desktop and gaming |
| Micro-ATX | 24.4 × 24.4 cm | Office and compact PCs (fits ATX cases) |
| Mini-ITX | 17 × 17 cm | Mini-PCs, HTPC, embedded systems |
| Laptops | Proprietary | No commercial standard |

### DDR generations

| Generation | Year | Frequency | Voltage | Module capacity | Pins | Max CL |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| DDR | 1996 | 266-400 MHz | 2.5 V | 128 MB - 1 GB | 184 | CL4 |
| DDR2 | 2004 | 400-1200 MHz | 1.8 V | 256 MB - 4 GB | 240 | CL6 |
| DDR3 | 2008 | 800-2600 MHz | 1.5 V | 1 - 8 GB | 240 | CL13 |
| DDR4 | 2014 | 1600-4600 MHz | 1.2 V | 8 - 64 GB | 288 | CL19 |

### Video connectors

| Connector | Signal |
| :--- | :--- |
| HDMI | Digital audio + video in HD |
| DisplayPort | Digital, high-resolution monitors |
| DVI | Transition between VGA and HDMI (digital/analog) |
| VGA | Analog, being phased out |

---

## Cheat Sheet

| Concept | Key point |
| :--- | :--- |
| Form factor | Sets board size; ATX (Intel) and ITX (VIA) families |
| Chipset | Old: northbridge + southbridge. Now: CPU has memory controller + PCIe x16, PCH/FCH handles the rest |
| Socket | LGA (pins on the board, Intel) vs PGA (pins on the CPU, classic AMD) |
| Cache | L1 fastest/smallest, L3 slowest/largest |
| TDP | Max heat the cooling must dissipate (W) |
| CISC vs RISC | x86 complex instructions vs ARM simple, low power |
| DRAM vs SRAM | Needs refresh (main RAM) vs no refresh (cache) |
| ROM family | ROM, PROM, EPROM (UV), EEPROM (electrical) |
| DAS / NAS / SAN | Direct disk / network file server / block-level storage network |

---

## Exam Checklist
- [ ] Name the form factors and their uses.
- [ ] Explain the chipset (old vs modern) and socket types.
- [ ] Identify RAM slots, dual/quad channel, PCIe slots and connectors.
- [ ] Describe CPU features: registers, cache levels, frequency, MIPS, FLOPS, TDP, cores, threads, 32/64 bits.
- [ ] Compare CISC and RISC, Intel and AMD.
- [ ] Explain RAM parameters (capacity, frequency, bus width, CAS latency) and DRAM vs SRAM.
- [ ] Know the DDR generations and ROM types.
- [ ] Compare HDD, SSD, NVMe and optical storage; explain DAS, NAS and SAN.
- [ ] Name expansion cards and classify peripherals.
