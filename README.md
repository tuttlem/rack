# Clojure Modular Synth (Mono-Summing)

A tiny **real-time modular synthesizer** engine written in Clojure, using Java Sound for audio output.  
It’s REPL-friendly, patchable, and extensible — perfect for experimenting with oscillators, modulation, and signal routing.

---

## Features

- 🎛 **Voltage Controlled Oscillator (VCO)** — multiple waveform outputs (`:sine-out`, `:square-out`, `:saw-out`, `:rev-saw-out`)
- 🌊 **Low Frequency Oscillator (LFO)** — perfect for pitch, amplitude, or filter modulation
- 🔊 **Voltage Controlled Amplifier (VCA)** — amplitude modulation via CV
- 🎚 **Main Mixer** — mono-summing output with adjustable gain
- 🔌 **Patch Cables** — connect any module output to any module input
- ⚡ **Live REPL Control** — tweak parameters while audio is running
- 🎶 **Mono Summing** — stack oscillators for chords, fat detuned leads, etc.

---

## Quick Start

1. **Start a REPL** (Clojure CLI or Leiningen) and load the synth core:

   ```clojure
   (require 'rack.core :reload)
   (alias 'rack 'rack.core)
   ```

2. **Build a simple patch:**

   ```clojure
   (rack/reset-patch!)

   ;; Three oscillators for a chord
   (rack/vco "vco1" {:freq 220.0 :amp 0.18})
   (rack/vco "vco2" {:freq 261.63 :amp 0.18})
   (rack/vco "vco3" {:freq 329.63 :amp 0.18})

   ;; Route all to main mixer
   (doseq [id ["vco1" "vco2" "vco3"]]
     (rack/add-cable id "sine-out" "main-mixer" "in" 0.33))

   ;; Start audio
   (rack/start-audio!)
   ```

3. **Tweak live from the REPL:**

   ```clojure
   (rack/set-param! "vco1" :freq 440.0)
   (rack/set-param! "main-mixer" :gain 0.6)
   ```

4. **Stop audio:**
   ```clojure
   (rack/stop-audio!)
   ```

---

## Module Reference

### VCO — Voltage Controlled Oscillator
- **Inputs:**
  - `:pitch` — control voltage in `[-1..1]`, scaled by `:pitch-depth`
- **Outputs:**
  - `:sine-out`, `:square-out`, `:saw-out`, `:rev-saw-out`
- **Parameters:**
  - `:freq` (Hz, default `220.0`)
  - `:amp` (0.0–1.0, default `0.2`)
  - `:pitch-depth` (Hz, default `50.0`)

### LFO — Low Frequency Oscillator
- **Outputs:**
  - `:sine-out`
- **Parameters:**
  - `:freq` (Hz, default `2.0`)
  - `:amp` (0.0–1.0, default `1.0`)

### VCA — Voltage Controlled Amplifier
- **Inputs:**
  - `:in` — audio
  - `:cv` — control voltage in `[-1..1]`
- **Outputs:**
  - `:out` — amplitude-modulated audio
- **Parameters:**
  - `:bias` (offset gain, default `0.0`)

### Main Mixer
- **Inputs:**
  - `:in` — mono-summed input
- **Outputs:**
  - `:out` — final mono mix
- **Parameters:**
  - `:gain` (master output level, default `0.8`)

---

## Patch Functions

```clojure
(vco id params)  ;; create VCO
(lfo id params)  ;; create LFO
(vca id params)  ;; create VCA

(add-cable from-id from-port to-id to-port [gain]) ;; patch an output to an input
(set-param! id key value)                          ;; change parameter live
(reset-patch!)                                     ;; clear all modules and cables
(start-audio! [sr block-size])                     ;; start real-time audio
(stop-audio!)                                      ;; stop audio
(list-mixers)                                      ;; list available output devices
```

---

## Example: Tremolo

```clojure
(reset-patch!)
(vco "osc1" {:freq 220 :amp 0.25})
(lfo "mod1" {:freq 5.0 :amp 1.0})
(vca "amp1" {:bias 0.5})

(add-cable "osc1" "sine-out" "amp1" "in")
(add-cable "mod1" "sine-out" "amp1" "cv")
(add-cable "amp1" "out" "main-mixer" "in")

(start-audio!)
```

---

## License
MIT — do whatever you like, just credit the original author(s).

---

**Note:** This is a prototype and not designed for ultra-low-latency professional use. For serious work, you’d wrap this architecture in a native audio library like [PortAudio](http://www.portaudio.com/) or [JACK](https://jackaudio.org/).
