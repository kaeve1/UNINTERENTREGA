# Gera o Diagrama de Caso de Uso UML da API Baozi Store (docs/caso_de_uso.png)
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
from matplotlib.patches import Ellipse, Rectangle, FancyArrowPatch

grupos = [
    ("Cliente", ["Cadastrar Cliente", "Listar Clientes", "Consultar Cliente por ID", "Apagar Cliente"]),
    ("Produto", ["Cadastrar Produto", "Listar Produtos", "Consultar Produto por ID", "Apagar Produto"]),
    ("Pedido", ["Registrar Pedido", "Listar Pedidos", "Consultar Pedido por ID", "Apagar Pedido"]),
]

fig, ax = plt.subplots(figsize=(11, 14))
ax.set_xlim(0, 11)
ax.set_ylim(0, 14)
ax.axis("off")

# limite do sistema
ax.add_patch(Rectangle((3.2, 0.4), 7.5, 13.0, fill=False, lw=1.8))
ax.text(6.95, 13.05, "API REST Baozi Store", ha="center", fontsize=15, weight="bold")

# ator (boneco UML)
ax_x, ax_y = 1.3, 7.2
ax.add_patch(plt.Circle((ax_x, ax_y + 0.9), 0.28, fill=False, lw=1.8))
ax.plot([ax_x, ax_x], [ax_y + 0.62, ax_y - 0.3], "k", lw=1.8)
ax.plot([ax_x - 0.5, ax_x + 0.5], [ax_y + 0.3, ax_y + 0.3], "k", lw=1.8)
ax.plot([ax_x, ax_x - 0.4], [ax_y - 0.3, ax_y - 0.95], "k", lw=1.8)
ax.plot([ax_x, ax_x + 0.4], [ax_y - 0.3, ax_y - 0.95], "k", lw=1.8)
ax.text(ax_x, ax_y - 1.35, "Usuário da API", ha="center", fontsize=12, weight="bold")

cx, y = 5.6, 12.2
pos = {}
for nome_grupo, casos in grupos:
    ax.text(3.45, y + 0.45, nome_grupo, fontsize=11, style="italic", color="#555")
    for caso in casos:
        ax.add_patch(Ellipse((cx, y), 3.6, 0.72, fill=True, fc="#eef3ff", ec="k", lw=1.4))
        ax.text(cx, y, caso, ha="center", va="center", fontsize=11)
        ax.plot([ax_x + 0.55, cx - 1.8], [ax_y + 0.3, y], "k", lw=0.9)
        pos[caso] = y
        y -= 0.95
    y -= 0.35

# include: registrar pedido valida cliente e produto existentes
iy = pos["Registrar Pedido"]
ax.add_patch(Ellipse((9.0, iy - 0.95), 2.9, 0.9, fill=True, fc="#fff6e5", ec="k", lw=1.4))
ax.text(9.0, iy - 0.95, "Validar Cliente\ne Produto", ha="center", va="center", fontsize=10.5)
ax.add_patch(FancyArrowPatch((cx + 1.8, iy), (8.1, iy - 0.62), arrowstyle="->",
                             mutation_scale=16, lw=1.2, linestyle="--"))
ax.text(7.95, iy - 0.05, "«include»", fontsize=10, ha="center")

plt.savefig(__file__.replace(".py", ".png"), dpi=150, bbox_inches="tight", facecolor="white")
