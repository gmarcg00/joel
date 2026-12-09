# -*- coding: utf-8 -*-

# from odoo import models, fields, api


# class taller_mecanico(models.Model):
#     _name = 'taller_mecanico.taller_mecanico'
#     _description = 'taller_mecanico.taller_mecanico'

#     name = fields.Char()
#     value = fields.Integer()
#     value2 = fields.Float(compute="_value_pc", store=True)
#     description = fields.Text()
#
#     @api.depends('value')
#     def _value_pc(self):
#         for record in self:
#             record.value2 = float(record.value) / 100

from . import cliente
from . import vehiculo
from . import pieza
from . import reparacion