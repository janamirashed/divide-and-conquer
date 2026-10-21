import subprocess
import csv
import io
from collections import defaultdict
import matplotlib.pyplot as plt

# jar is one level up in target/
jar = "../target/divide-and-conquer-1.0.0.jar"
main = "com.algorithms.selection.BenchmarkRunner"

# run the java benchmark and grab stdout
print("running benchmark, takes a bit...")
out = subprocess.run(
    ["java", "-Xmx512m", "-cp", jar, main],
    capture_output=True, text=True, check=True
).stdout

# parse csv
data = defaultdict(lambda: {"n": [], "avg_ms": []})
for row in csv.DictReader(io.StringIO(out)):
    data[row["algorithm"]]["n"].append(int(row["n"]))
    data[row["algorithm"]]["avg_ms"].append(float(row["avg_ms"]))

# plot
fig, ax = plt.subplots(figsize=(9, 5))

colors  = {"Randomized": "#2196F3", "Deterministic": "#FF9800", "NativeSort": "#F44336"}
markers = {"Randomized": "o",       "Deterministic": "s",       "NativeSort": "^"}

for algo, vals in sorted(data.items()):
    ax.plot(vals["n"], vals["avg_ms"],
            label=algo,
            color=colors.get(algo, "gray"),
            marker=markers.get(algo, "o"),
            linewidth=2, markersize=6)

ax.set_xscale("log")
ax.set_yscale("log")
ax.set_xlabel("input size (n)")
ax.set_ylabel("avg time (ms)")
ax.set_title("selection algorithms — k = n/2, 20 trials each")
ax.legend()
ax.grid(True, which="both", linestyle="--", alpha=0.5)

plt.tight_layout()
plt.savefig("benchmark.png", dpi=150)
print("saved to analysis/benchmark.png")
