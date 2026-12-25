"""Recreate the small, empty vanilla NBT structure used by Forge GameTests."""
import gzip
from pathlib import Path
import struct


def string(value):
    encoded = value.encode("utf-8")
    return struct.pack(">H", len(encoded)) + encoded


def tag(kind, name, payload):
    return bytes([kind]) + string(name) + payload


content = tag(3, "DataVersion", struct.pack(">i", 3465))
content += tag(9, "size", bytes([3]) + struct.pack(">iiii", 3, 7, 7, 7))
content += tag(9, "palette", bytes([10]) + struct.pack(">i", 1)
               + tag(8, "Name", string("minecraft:air")) + b"\x00")
content += tag(9, "blocks", bytes([10]) + struct.pack(">i", 0))
content += tag(9, "entities", bytes([10]) + struct.pack(">i", 0))
destination = Path(__file__).parent / "resources/data/minecraftpokemon/structures/iridium_empty.nbt"
destination.parent.mkdir(parents=True, exist_ok=True)
destination.write_bytes(gzip.compress(tag(10, "", content + b"\x00"), mtime=0))
