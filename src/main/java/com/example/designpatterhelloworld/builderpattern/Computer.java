package com.example.designpatterhelloworld.builderpattern;

// Product
public class Computer {
    private final String CPU;
    private final String GPU;
    private final String RAM;
    private final String DISK;

    public Computer(String CPU, String GPU, String RAM, String DISK) {
        this.CPU = CPU;
        this.GPU = GPU;
        this.RAM = RAM;
        this.DISK = DISK;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "CPU='" + CPU + '\'' +
                ", GPU='" + GPU + '\'' +
                ", RAM='" + RAM + '\'' +
                ", DISK='" + DISK + '\'' +
                '}';
    }

    // Builder
    public static class Builder {
        private String CPU;
        private String GPU;
        private String RAM;
        private String DISK;

        public Builder setCPU(String CPU) {
            this.CPU = CPU;
            return this;
        }

        public Builder setGPU(String GPU) {
            this.GPU = GPU;
            return this;
        }

        public Builder setRAM(String RAM) {
            this.RAM = RAM;
            return this;
        }

        public Builder setDISK(String DISK) {
            this.DISK = DISK;
            return this;
        }

        public Computer build() {
            return new Computer(CPU, GPU, RAM, DISK);
        }
    }
}
